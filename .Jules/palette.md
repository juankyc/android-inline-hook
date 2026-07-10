## 2025-01-24 - [Micro-UX focus and Environment Constraints]
**Learning:** Build system upgrades (Gradle/AGP) in legacy Android projects are high-risk and often rejected as out-of-scope for micro-UX changes, even if required for the current environment.
**Action:** Prioritize logic-based verification (e.g., grep) and keep UX changes strictly focused on high-impact, low-line-count improvements (like clipboard interaction) when the environment limits full build/lint capabilities.

## 2025-01-24 - [Accessibility for Technical Sample Apps]
**Learning:** Terminal commands in sample apps should be copyable and accessible. Adding 'android:contentDescription' to interactive TextViews prevents them from being read as plain text by screen readers without an action context.
**Action:** Always provide 'android:foreground="?android:attr/selectableItemBackground"' and a descriptive 'android:contentDescription' for copyable command elements.
