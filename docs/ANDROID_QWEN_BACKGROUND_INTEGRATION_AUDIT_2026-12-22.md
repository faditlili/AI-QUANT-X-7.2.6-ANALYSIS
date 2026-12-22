# Android Qwen + background engine integration audit — 2026-12-22

Branch: `repair/7.2.6-audit-and-fixes`

Scope: static inspection of the APK-decompiled Java/Kotlin output, Android manifest, Dashboard JavaScript, and native bridge. This is not a Gradle build or device runtime validation.

## Verified wiring

1. `AndroidManifest.xml` declares `EngineForegroundService`, `FOREGROUND_SERVICE`, `FOREGROUND_SERVICE_SPECIAL_USE`, and `WAKE_LOCK`; the service has `stopWithTask=false`.
2. The trading-engine UI action calls `EngineForegroundService.requestStart(context)`.
3. The service enters foreground mode, acquires a CPU WakeLock, and starts `PythonEngineController`. It exposes explicit STOP and RESTART actions.
4. `QwenRuntimeProvider` holds process-level singleton references for `ModelSessionController` and `DualModelOrchestrator`.
5. Successful primary generation schedules the MLC reviewer. The reviewer checks installation and applies `ModelMemoryPolicy` before loading/inference.
6. `MlcReviewerRuntime` uses a single Mutex gate for its suspend operations (preload/release/import/review).
7. `QwenRuntimeBridge` exposes primary state, loaded state, and reviewer state. `MainActivity.NativeActions` exposes the same three values to the dashboard.
8. `pro_signals.js` maps reviewer states IDLE, WAITING, LOADING, REVIEWING, COMPLETE, DEFERRED, UNAVAILABLE, and ERROR. Primary STOPPING and ERROR mappings precede the loaded-only fallback.

## Findings requiring source-level correction

### F1 — Qwen inference is explicitly cancelled when the app leaves the foreground

In `AppRootKt`, the lifecycle observer handles `Lifecycle.Event.ON_STOP` by:
- cancelling the active reviewer job;
- cancelling primary generation;
- calling `MlcReviewerRuntime.abort()`.

The Compose disposal path repeats cancellation and abort. This means an in-flight Qwen request/review is not designed to continue while the Activity is stopped or destroyed. It does not by itself prove that the already-loaded model weights are unloaded; those runtime instances are process-level singletons.

**Required correction:** move ownership of long-running Qwen jobs and their status flows out of the Activity/Compose scope into an application-scoped coordinator (or a dedicated service-owned coordinator). UI lifecycle should detach observers, not cancel engine work. Keep an explicit user cancellation action and memory-pressure cancellation policy. Do not simply delete all cancellation calls: cancellation on explicit user request, model replacement, and genuine memory pressure remains necessary.

### F2 — The two inference engines do not share a unified resource scheduler

The primary runtime is serialized by `ModelSessionController`; MLC has its own independent Mutex. The reviewer checks available RAM against reviewer model file size using a fixed headroom policy. The two locks do not coordinate peak runtime allocations, primary context/KV cache, MLC workspace, or simultaneous inference.

**Required correction:** introduce a process-wide inference/resource arbiter with explicit primary-interactive and reviewer-background priorities. Reviewer work should yield/defer while primary interactive generation is active or when the measured memory budget is insufficient. Preserve both loaded models when safe, but do not require simultaneous inference to claim that both engines are coordinated.

### F3 — MLC abort bypasses the MLC Mutex

`MlcReviewerRuntime.abort()` directly calls `MLCEngine.abort()` without acquiring the gate. This may be intentional because abort must interrupt an in-flight native generation, but thread-safety and races with unload/terminate must be confirmed against the MLC runtime contract.

**Required correction:** keep abort as an interrupt signal only if the native API guarantees thread safety; serialize unload/terminate behind the active review job and confirm the job has completed before clearing engine references.

### F4 — Foreground service lifetime and Python engine lifetime need one owner

The service starts/stops/restarts `PythonEngineController`, but `onDestroy()` releases the WakeLock and cancels the service coroutine scope without an explicit controller stop in the inspected decompiled output. Confirm whether the controller is intentionally process-owned and whether service destruction can leave a running Python engine without its foreground-service notification.

**Required correction:** define one lifecycle owner and make service start/stop/restart idempotent. A service teardown must either stop the Python engine or transfer ownership to a documented process-level manager; it must not leave an untracked background engine.

## Test evidence

A Node.js static integration contract test was added at:

`tests/android_qwen_integration_contract.test.cjs`

It checks manifest/service wiring, service invocation, singleton provider references, primary-to-reviewer scheduling, memory guard, MLC gate presence, native bridge methods, and dashboard state mapping.

Static contract checks executed against the current branch: **13 passed / 13 checked**. These checks are source-structure checks only; they do not execute Android services, native inference, MLC, lifecycle transitions, or actual memory pressure.

## Build-source limitation

The inspected Java files are JADX output under `java-decompiled/`. They are useful for tracing APK behavior but are not the original Kotlin/Gradle source. The connected GitHub repository `faditlili/AIQX-ANDROID-PUBLISH` did not expose the original Kotlin paths during this inspection (repository contents request returned 404). Therefore no production Kotlin/Gradle implementation was changed in this commit.

The production corrections above must be applied to the original Android project source, then validated with:
- Gradle compile and APK build;
- install/launch on the target Android device;
- start trading engine, leave app/background it, and verify service notification + Python engine heartbeat;
- run primary Qwen inference, background the app, and verify expected continuation/cancellation policy;
- run MLC reviewer while primary is idle and while primary interactive generation is active;
- force low-memory callbacks and verify reviewer deferral/release without corrupting primary state;
- repeat start/stop/restart and process recreation tests;
- verify dashboard states against native StateFlow/runtime states, not mocked values.

No claim of APK build or device runtime success is made by this audit.
