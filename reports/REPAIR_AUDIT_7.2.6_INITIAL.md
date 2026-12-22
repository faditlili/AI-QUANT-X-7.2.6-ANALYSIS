# AI-QUANT-X Android 7.2.6 — Initial Repair Audit

Date: 2026-12-22
Working branch: `repair/7.2.6-audit-and-fixes`
Baseline APK: `AI-QUANT-X-7.2.6-build11-REPAIRED.apk`
Baseline SHA-256: `f2936caaab1c96a77d2e16758c5cd1c681aa605f1f029f3951158846eb81f75c`

## Scope and evidence boundary

This is an initial source/decompilation audit of the ANALYSIS snapshot, not a device test and not a completed repair. The APK digest recorded in `reference/SHA256SUMS.txt` matches the baseline digest recorded in the snapshot README and the project handover notes. The original APK remains outside this repository.

The private memory repository was reviewed for the project decisions and prior Android/Qwen findings. Its central rule applies: historical observations are not current runtime proof. Preserve the baseline APK, keep changes isolated from `main`, and distinguish source inspection from build/install/inference validation.

## Repository and rebuildability

- The README explicitly identifies this as a reverse-engineered snapshot, not the original Gradle/Android Studio project.
- `apktool-resources/` contains decoded manifest/resources/assets/native libraries and raw DEX files. The Apktool log records copying `classes.dex` through `classes13.dex`.
- `java-decompiled/sources/` is JADX 1.5.7 output. The JADX log reports 6,705 classes processed with 332 decompilation errors. Decompiled Java is not guaranteed to compile.
- The repository documentation does not identify a Gradle project or an original Kotlin source tree. The GitHub-indexed files reviewed so far did not expose a Smali source tree. This is not enough to certify a complete Apktool rebuild tree; a full tree inventory and local Apktool validation are still required.
- `AndroidManifest.xml` currently has `android:debuggable="true"`. This is a release-hardening issue to address in a production rebuild, not a reason to alter the baseline.
- Therefore, editing JADX Java files alone cannot produce a trustworthy APK. A viable repair path must either recover the original Gradle source project or establish a verified DEX/Smali patch-and-repack workflow against the exact baseline, including resource packaging, native libraries, alignment, and signing.

## Qwen findings visible in the 7.2.6 snapshot

### Confirmed by source inspection

1. `QwenRuntimeBridge.generateInternal()` calls Kotlin `runBlocking` around the suspend generation request. This is a synchronous bridge boundary. Whether it blocks a critical UI/Python thread in the actual call path must be traced before assigning it as the root cause.
2. `ModelSessionController` owns a coroutine Mutex, cancellation epoch, background request tracking, and interactive waiter tracking. `cancelGeneration()` increments the cancellation epoch and calls the runtime cancellation method.
3. The JADX output for `ModelSessionController.generateInternal(...)` is unusable: JADX explicitly skipped the method body after a type-inference overflow (2,426 instruction units). This method is central to queue admission, lock acquisition, cancellation, and generation; its behavior cannot be certified from the reconstructed Java.
4. `DualModelOrchestrator` exposes primary generation, reviewer scheduling, and primary cancellation. The source shows that a successful primary result schedules review; cancellation and native runtime behavior still require inspection against DEX/Smali or original Kotlin source.
5. `MlcReviewerRuntime.isLoaded()` returns true when engine, model path, and model library are non-null. This indicates a configured/retained runtime object, not proof that a reviewer inference has completed successfully.
6. The dashboard's `pro_signals.js` reads primary and reviewer states through the Android bridge. However, `modelState()` immediately returns “Ready” whenever the primary `loaded` boolean is true, before evaluating the detailed primary state string. Consequently, a loaded runtime can be shown as Ready even if the detailed state is not a ready/idle state. This is a concrete UI state-mapping defect.
7. The reviewer display maps states such as IDLE, WAITING, LOADING, REVIEWING, COMPLETE, DEFERRED, UNAVAILABLE, and ERROR. It uses a separate reviewer state string, but that string is a status field and does not by itself prove reviewer inference.

### Not established

- The exact queue/cancellation behavior inside `generateInternal`.
- Whether the C++ JNI mutex blocks status checks during inference in this 7.2.6 APK.
- Whether Python event-loop starvation occurs in this APK.
- Whether the primary model returns tokens on the actual device.
- Whether MLC reviewer inference works, whether OpenCL is used, or whether primary/reviewer handoff is stable.
- Whether Telegram polling or market WebSocket connectivity is currently healthy.

## Initial repair priorities

1. Establish a reproducible rebuild route before editing application bytecode.
2. Inspect raw DEX for the exact `ModelSessionController.generateInternal` implementation and JNI lock/cancel behavior; do not infer missing method logic from JADX.
3. Correct the primary status mapping so “loaded” is not treated as equivalent to “ready”, and define explicit truthful states for loaded, generating, stopping, and error.
4. Trace the end-to-end primary prompt path through Compose, bridge, controller, JNI/native generation, and persisted/rendered response.
5. Verify reviewer scheduling and preemption separately after primary inference is reliable.
6. Inspect dashboard API timeout/overlap and Telegram polling only after the primary inference path has evidence.

## Current status

- Branch created from the ANALYSIS snapshot commit `edd2855acb5a21aae6b45a6f34c860251b23849f`.
- No application source, DEX, manifest, APK, or baseline file has been modified.
- No APK has been rebuilt, signed, installed, or tested.
- This report records initial findings only. It is not a claim that any defect has been repaired.
