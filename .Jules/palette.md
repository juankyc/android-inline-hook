## 2025-01-24 - [Developer-centric micro-UX in sample apps]
**Learning:** For technical sample apps, providing easy ways to copy terminal commands (like ADB) to the clipboard significantly improves developer experience. Persisting the state of library loading (native operations) across configuration changes ensures a consistent UI state (e.g., keeping buttons disabled after orientation change).
**Action:** Always make terminal-like commands copyable with visual feedback (Toast) and use `onSaveInstanceState` to persist UI states derived from irreversible native operations.
