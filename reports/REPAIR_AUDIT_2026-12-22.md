# AI-QUANT-X Android 7.2.6 — Repair audit checkpoint (2026-12-22)

## Scope and baseline

- Analysis repository: `faditlili/AI-QUANT-X-7.2.6-ANALYSIS`
- Baseline APK: `AI-QUANT-X-7.2.6-build11-REPAIRED.apk`
- Baseline SHA-256: `f2936caaab1c96a77d2e16758c5cd1c681aa605f1f029f3951158846eb81f75c`
- Baseline size: 175,647,430 bytes
- Work branch: `audit/7.2.6-repair-prep-2026-12-22`
- No changes were made to the APK release repository, the Python parent repository, or the private memory repository.

## Changes applied on this branch

### 1. Dashboard refresh overlap

File: `apktool-resources/assets/original-dashboard/pro_core.js`

- Removed the navigation path's unconditional reset of `Q._busy`.
- A refresh request arriving while another refresh is active now sets a single pending-refresh flag instead of starting a concurrent refresh.
- The active refresh drains that pending request after its `finally` block releases the busy flag.
- This addresses the confirmed race where `Q.go()` could clear the lock while a previous refresh was still running, allowing overlapping dashboard requests during navigation.
- Commit: `230fabefbba72bafdef10bff011923444a143e52`

### 2. Truthful primary Qwen status

File: `apktool-resources/assets/original-dashboard/pro_signals.js`

- Removed the unconditional shortcut that displayed READY whenever the primary model reported `loaded=true`.
- The UI now distinguishes explicit READY/LOADED, RUNNING/ACTIVE, GENERATING, STOPPING, and VERIFYING states.
- If the model reports loaded but its state is unknown, the UI reports an unconfirmed state rather than READY.
- Reviewer-specific states remain separately mapped.
- Commit: `92fbaa54752dce7ff184ffee37f7b1a1ee26b4b1`

## Findings that affect the next repair stage

### Qwen runtime architecture

- The APK exposes `AIQXNative` through MainActivity's WebView JavaScript interface.
- `QwenRuntimeBridge` exposes model state, reviewer state, generation, background request registration, and background cancellation.
- `NativeRuntime` declares `nativeGenerateStream`, token callback, native cancellation, and loaded-state methods.
- `ModelSessionController` contains a Mutex, cancellation epoch, background-request tracking, and interactive waiter counters.
- However, JADX failed to reconstruct the controller's `generateInternal` method: the method dump was skipped after a type-inference overflow involving 2,426 instruction units, and the reconstructed method throws UnsupportedOperationException. This is a decompiler limitation, not proof that the APK's DEX method throws at runtime.
- Therefore, do not patch or replace this critical method using the reconstructed Java text. Any change to it must be made from verified smali/DEX-level material or from the original Android Gradle source.

### Streaming, cancellation, and dual-engine UI

- `NativeRuntime` declares a token-callback `nativeGenerateStream` method and native cancellation methods.
- `QwenNativeRuntime.generateStream` dispatches native generation on the IO dispatcher and forwards callback tokens.
- The Compose assistant send path creates a token channel, starts a stream collector, and calls `DualModelOrchestrator.generatePrimary` with a token callback.
- The assistant UI includes an explicit stop action that calls `DualModelOrchestrator.cancelPrimary()`.
- `DualModelOrchestrator` exposes primary cancellation and reviewer cancellation; its source schedules an MLC review after the primary response and marks cancelled reviews as deferred to prioritize interactive chat.
- These are structural/source observations only. They do not prove that native token callbacks arrive correctly, cancellation interrupts a running native generation, or the reviewer runs successfully on the device.
- JADX also failed to reconstruct the Compose stream collector's `invokeSuspend` method and replaced it with an UnsupportedOperationException stub in the reconstructed Java file. Do not treat that stub as APK runtime behavior or patch it as if it were original source.

### Rebuild feasibility

- The extraction log records raw `classes.dex` through `classes13.dex` being copied.
- The repository contains those raw DEX files.
- Expected smali paths for the Qwen bridge were not found in this repository during targeted checks. A complete directory inventory is still required before deciding whether Apktool can rebuild this snapshot directly.
- Decompiled Java is not the original Kotlin source and is not a valid Gradle project. Do not assume editing JADX output produces a working APK.
- No APK build, signing, installation, or device test has been performed from this branch.

### Additional open findings

- `apktool-resources/AndroidManifest.xml` currently has `android:debuggable="true"`. This must be reviewed for a production artifact, but the manifest has not been changed in this checkpoint.
- `pro_core.js` still uses fetch requests without a per-request timeout/AbortController. The 4-second refresh timer is present. This remains a follow-up item; the current patch only prevents overlapping refresh cycles.
- Native C++ source is not present in the reviewed decompiled Java files; the APK contains native libraries. Do not claim a native locking or cancellation fix without examining the actual library or original source.

## Verification performed

- Both edited JavaScript files were fetched again from the work branch after the commits; the expected changes were present.
- No JavaScript runtime/browser test was run.
- No APK rebuild or device test was run.
- No model inference or Telegram live test was run.

## Next steps

1. Complete a repository-wide inventory of Apktool output and establish whether smali is present anywhere, not just at the expected bridge paths.
2. Inspect the exact DEX-backed Qwen call chain and the Kotlin state/Compose wiring, keeping JADX decompilation failures separate from runtime behavior.
3. Check the two-model state mapping against the actual enum and reviewer state machine.
4. Inspect Telegram polling and engine/network request paths in the packaged Python payload; do not infer behavior from the Python parent repository.
5. Only after a reproducible rebuild path is established, decide whether further APK-level patches are safe. Keep all changes on this branch and preserve the baseline APK unchanged.

## Evidence labels

- **Changed:** two dashboard JavaScript files listed above.
- **Read-back verified:** the two changes were fetched from the branch after update.
- **Identified, not changed:** debuggable manifest flag; fetch timeout; Qwen controller decompilation gap; rebuild inventory.
- **Not tested:** JavaScript runtime, APK rebuild/signature, installation, Qwen inference, Telegram, WebSocket/reconnect, two-engine handoff.
