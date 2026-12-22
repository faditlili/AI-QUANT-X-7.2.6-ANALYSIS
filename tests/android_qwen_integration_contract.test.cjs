const fs = require("node:fs");
const path = require("node:path");
const assert = require("node:assert/strict");

const root = path.resolve(__dirname, "..");
const read = (p) => fs.readFileSync(path.join(root, p), "utf8");
const files = {
  manifest: read("apktool-resources/AndroidManifest.xml"),
  service: read("java-decompiled/sources/com/aiquantx/android/EngineForegroundService.java"),
  activity: read("java-decompiled/sources/com/aiquantx/android/MainActivity.java"),
  tradingScreen: read("java-decompiled/sources/com/aiquantx/android/TradingEngineScreenKt$TradingEngineScreen$2$1$1$1$1.java"),
  provider: read("java-decompiled/sources/com/aiquantx/modelmanager/QwenRuntimeProvider.java"),
  controller: read("java-decompiled/sources/com/aiquantx/modelmanager/ModelSessionController.java"),
  orchestrator: read("java-decompiled/sources/com/aiquantx/modelmanager/DualModelOrchestrator.java"),
  mlc: read("java-decompiled/sources/com/aiquantx/modelmanager/MlcReviewerRuntime.java"),
  bridge: read("java-decompiled/sources/com/aiquantx/android/QwenRuntimeBridge.java"),
  appRoot: read("java-decompiled/sources/com/aiquantx/ui/AppRootKt.java"),
  signals: read("apktool-resources/assets/original-dashboard/pro_signals.js"),
};

let passed = 0;
let failed = 0;
const warnings = [];
function check(name, fn) {
  try { fn(); passed++; console.log("PASS " + name); }
  catch (error) { failed++; console.error("FAIL " + name + ": " + error.message); }
}
function has(source, pattern, message) {
  assert.match(source, pattern, message);
}

check("foreground service declared and not stopped with task", () => {
  has(files.manifest, /android:name="com\.aiquantx\.android\.EngineForegroundService"[^>]*android:stopWithTask="false"/);
  has(files.manifest, /android\.permission\.FOREGROUND_SERVICE/);
  has(files.manifest, /android\.permission\.WAKE_LOCK/);
});
check("service promotes itself before engine work", () => {
  has(files.service, /startForegroundCompat\(\)/);
  has(files.service, /acquireCpuWakeLock\(\)/);
  has(files.service, /PythonEngineController\.INSTANCE/);
  has(files.service, /\.start\(absolutePath/);
});
check("service exposes explicit stop and restart actions", () => {
  has(files.service, /ACTION_STOP/);
  has(files.service, /ACTION_RESTART/);
  has(files.service, /requestStop\(Context context\)/);
  has(files.service, /requestRestart\(Context context\)/);
});
check("trading UI requests the foreground service", () => {
  has(files.tradingScreen, /EngineForegroundService\.INSTANCE\.requestStart/);
});
check("Qwen provider owns singleton primary and dual orchestrator", () => {
  has(files.provider, /private static volatile ModelSessionController instance/);
  has(files.provider, /private static volatile DualModelOrchestrator dualInstance/);
  has(files.provider, /ModelSessionController controller\(\)/);
});
check("primary generation schedules reviewer only after success", () => {
  has(files.orchestrator, /if \(result instanceof RuntimeResult\.Success\) \{\s*scheduleReview\(/);
});
check("reviewer checks installed model and memory before inference", () => {
  has(files.orchestrator, /ReviewStatus\.UNAVAILABLE/);
  has(files.orchestrator, /ModelMemoryPolicy\.INSTANCE\.isLowMemory\(reviewerBytes, available\)/);
  has(files.orchestrator, /ReviewStatus\.DEFERRED/);
});
check("MLC serializes preload, release, and review with one gate", () => {
  has(files.mlc, /private static final Mutex gate/);
  has(files.mlc, /BuildersKt\.withContext\(Dispatchers\.getIO\(\)/);
  has(files.mlc, /withLock/);
});
check("native bridge exposes primary and reviewer states", () => {
  has(files.bridge, /modelState\(\)/);
  has(files.bridge, /reviewerState\(\)/);
  has(files.bridge, /isModelLoaded\(\)/);
  has(files.activity, /getQwenModelState\(\)/);
  has(files.activity, /getQwenReviewerState\(\)/);
});
check("dashboard maps reviewer lifecycle states", () => {
  for (const state of ["IDLE", "WAITING", "LOADING", "REVIEWING", "COMPLETE", "DEFERRED", "UNAVAILABLE", "ERROR"]) {
    assert.ok(files.signals.includes('key === "' + state + '"') || files.signals.includes('key === "' + state + '" ||'), "missing " + state);
  }
});
check("dashboard does not promote loaded ERROR or STOPPING to READY", () => {
  const start = files.signals.indexOf("function modelState(");
  const end = files.signals.indexOf("\n  function row(", start);
  assert.ok(start >= 0 && end > start, "modelState function not found");
  const fn = files.signals.slice(start, end);
  assert.ok(fn.indexOf("/STOPPING|CANCELLING|CANCELING/") < fn.indexOf("if (loaded)"), "loaded fallback precedes stopping guard");
  assert.ok(fn.indexOf("/ERROR|FAIL|NOT_FOUND|UNAVAILABLE/") < fn.indexOf("if (loaded)"), "loaded fallback precedes error guard");
});
check("review and primary cancellation are connected to Compose disposal", () => {
  has(files.appRoot, /cancelReview\(false, "أُوقفت المراجعة عند إغلاق واجهة التطبيق"\)/);
  has(files.appRoot, /cancelPrimary\(\)/);
  warnings.push("AppRoot disposal cancels active primary/reviewer work. This is safe cancellation, but means in-flight Qwen inference is not guaranteed to survive Activity/Compose destruction.");
});
check("MLC abort is separate from its mutex-protected release", () => {
  const abortAt = files.mlc.indexOf("public final void abort()");
  const releaseAt = files.mlc.indexOf("private final RuntimeResult releaseLocked()");
  assert.ok(abortAt >= 0 && releaseAt > abortAt);
  const abortBody = files.mlc.slice(abortAt, files.mlc.indexOf("\n    }", abortAt) + 6);
  assert.match(abortBody, /\.abort\(\)/);
  warnings.push("MLCEngine.abort() is invoked outside the MLC gate; verify the native runtime documents abort as thread-safe while review/release is active.");
});

console.log("\nStatic integration contract: " + passed + " passed, " + failed + " failed");
for (const warning of warnings) console.warn("WARN " + warning);
if (failed) process.exitCode = 1;
