## 2025-05-14 - [Visual Feedback for Native Operations]
**Learning:** In debug/sample apps performing native operations (like hooking), silent execution leads to user uncertainty. Immediate visual feedback via Toasts and button state changes significantly improves the developer experience by confirming action success.
**Action:** For buttons triggering library loading or native states, disable the button and update its text (e.g., 'lib... loaded') immediately upon success to provide clear state feedback and prevent redundant interactions.
