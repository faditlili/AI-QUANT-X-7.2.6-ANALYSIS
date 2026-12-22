# Qwen 1 / Qwen 2 Live Status Indicators

Date: 2026-12-22
Branch: `repair/7.2.6-audit-and-fixes`

## Implemented in the 7.2.6 dashboard asset snapshot

Changed:
- `apktool-resources/assets/original-dashboard/pro_signals.js`
- `apktool-resources/assets/original-dashboard/pro.css`

Both model cards are updated in the compact overview and the dedicated Models panel.

### Qwen 1 — Qwen3.5-2B GGUF

The primary indicator now maps the reported native `ModelState` separately:
- `NOT_INSTALLED`: Not loaded
- `VERIFYING`, `LOADING`: Loading / preparing
- `READY`, `RUNNING`: Active / ready
- Unknown state with `loaded=true` (including generic `LOADED`): Loaded, state unconfirmed
- `GENERATING`: Generating (animated live dot)
- `STOPPING`: Stopping (animated live dot)
- `ERROR` or unavailable: Unavailable
- Unknown raw state with loaded=true: Loaded, state unconfirmed (not falsely Ready)

The previous shortcut that converted every loaded=true state into Ready has been removed.

### Qwen 2 — Qwen3-0.6B MLC reviewer

The reviewer indicator distinguishes:
- `IDLE`: No review running (does not claim that the reviewer engine is loaded or ready)
- `WAITING` / `QUEUED`: Waiting for review (animated live dot)
- `LOADING`: Loading reviewer (animated live dot)
- `REVIEWING`: Reviewing now (animated live dot)
- `COMPLETE`: Review complete
- `DEFERRED`: Deferred for memory protection
- `UNAVAILABLE` / `NOT_INSTALLED`: Unavailable
- `ERROR` / `FAILED`: Reviewer error
- Unknown state: Status unknown

### Visual behavior

- A small status dot is retained in the existing status pill; no model icon position or card layout was redesigned.
- The dot pulses only during active transitions or work states (loading, generation, waiting/reviewing).
- Ready, completed, idle, unavailable, and error states remain steady.
- The pulse respects `prefers-reduced-motion`.
- Raw state is available as a title tooltip and the pill has `role=status` / `aria-live=polite`.

## Evidence and limitations

- The primary state enum in the decompiled snapshot includes `NOT_INSTALLED`, `VERIFYING`, `READY`, `LOADING`, `RUNNING`, `GENERATING`, `STOPPING`, and `ERROR`.
- The reviewer status enum includes `IDLE`, `WAITING`, `LOADING`, `REVIEWING`, `COMPLETE`, `UNAVAILABLE`, `DEFERRED`, and `ERROR`.
- The dashboard reads these values through its existing Android JavaScript bridge calls. This patch does not add a new native polling API or infer model health from file presence.
- The dashboard repaint cadence is inherited from the existing app. The animated dot reflects the last state reported by the bridge; it is not an independent hardware heartbeat or proof that tokens are being produced.
- No Android build, APK repack, install, device run, or live inference test has been performed. The change is committed only to this repair branch and does not modify `main` or the baseline APK.
