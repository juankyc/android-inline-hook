## 2024-05-13 - [Accessibility vs Metadata]
**Learning:** Adding `android:contentDescription` to a `TextView` that already contains meaningful, user-actionable text (like a shell command) can be counter-productive. It causes screen readers to read the description *instead* of the content, effectively hiding the actual data from the user.
**Action:** Only use `contentDescription` for non-textual elements (images, icons) or when the textual content is ambiguous. For actionable text, ensure the text itself is descriptive or use `android:hint` if appropriate.
