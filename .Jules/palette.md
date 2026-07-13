## 2025-01-24 - [Developer-centric Micro-UX Improvements]
**Learning:** In technical sample apps, providing easy ways to interact with developer-oriented information (like terminal commands) significantly improves the UX. Moving hardcoded strings to resources is a fundamental step for accessibility and maintainability. Visual feedback for interactive non-button elements is crucial.
**Action:** Always look for opportunities to make static developer info interactive (e.g., click-to-copy). Ensure all UI strings are in resources. Use `selectableItemBackground` for interactive `TextView`s.
