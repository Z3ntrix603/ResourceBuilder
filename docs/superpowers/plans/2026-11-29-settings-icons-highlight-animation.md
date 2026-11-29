# Settings, icons, highlights, and animation implementation plan

1. Add failing non-launching smoke contracts for the retained Settings pages, one icon per main tab, per-item inventory colors, and PNG/`.mcmeta` pairing.
2. Renumber and simplify `SettingsScreen`; replace the global highlight controls with an entry point to a dedicated item editor.
3. Add normalized per-item highlight colors to `VisualProfile`, update inventory rendering, and implement the editor with item icons, swatches, toggles, palette cycling, opacity, and defaults.
4. Add a code-rendered icon identity to every `StudioTab` and draw each icon in `StudioButton`.
5. Make imported animation metadata pairing explicit and testable in `LivePackManager` while retaining generated metadata through `TextureVariant.files()` and pack export.
6. Bump the 26.2 mod version, format, compile, run only non-Minecraft-launching verification, build the JAR, review the diff, commit, and push the current 26.2 branch.
