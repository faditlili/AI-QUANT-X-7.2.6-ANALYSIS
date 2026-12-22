# Qwen model is not an Android asset

The 1.28 GB GGUF is intentionally kept outside this source-assets directory and is not packaged in the APK.
Import `Qwen3.5-2B-Q4_K_M.gguf` from the assistant screen. The app verifies the exact size, GGUF header, and pinned SHA-256 before atomically storing it in app-private storage.

Expected size: `1280835840` bytes
Expected SHA-256: `aaf42c8b7c3cab2bf3d69c355048d4a0ee9973d48f16c731c0520ee914699223`
