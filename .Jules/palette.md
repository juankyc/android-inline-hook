## 2025-05-15 - State Feedback for Native Library Loading
**Learning:** For actions that change the global state of the application (like loading a native library or initializing a hook), providing only a Toast is insufficient because the button remains interactive, which can lead to confusion or redundant calls.
**Action:** Disable the triggering button and update its text (e.g., from "load lib.so" to "lib.so loaded") immediately upon success to provide persistent, clear state feedback and prevent redundant interactions.
