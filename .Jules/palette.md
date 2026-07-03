## 2026-07-03 - [Android Sample App Feedback Pattern]
**Learning:** For Android apps involving background or native operations (like library loading or hooking), immediate visual feedback via Toasts and button state updates (disabling + text change) significantly improves perceived responsiveness and prevents redundant interactions.
**Action:** Always implement 'click-disable-update' logic for one-way state transitions like library loading, and use Toasts to bridge the gap between UI actions and silent native/background processes.
