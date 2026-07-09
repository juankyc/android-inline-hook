## 2025-05-14 - [State Persistence and Accessibility in Sample Apps]
**Learning:** In Android sample apps, binary UI states (like library loading) must be persisted across configuration changes (e.g., rotation) using `onSaveInstanceState` to maintain a consistent UI. For interactive elements like copyable text, the `contentDescription` should describe the action (e.g., "Copy command") rather than repeating the text itself.
**Action:** Always implement state persistence for UI-critical flags and provide action-oriented accessibility descriptions for interactive elements.
