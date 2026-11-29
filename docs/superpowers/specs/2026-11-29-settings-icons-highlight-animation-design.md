# Settings, tab icons, inventory highlights, and animation metadata

## Scope

This update targets Minecraft 26.2 only. Minecraft must not be launched during implementation or verification.

## Settings cleanup

Remove these pages from the Settings navigation: Crystal glow, Ground items, Enchant glint, Zoom, Controls, and Window. Keep the underlying compatibility fields for old configuration files so an upgrade does not fail to load.

The remaining pages keep their existing behavior and are renumbered without changing their labels or defaults.

## Inventory highlight editor

Inventory Highlight becomes an item-by-item editor instead of one global color. The Settings page contains an opacity slider and opens a dedicated clean editor. The editor lists common PvP items with their real item icon, an on/off state, a visible color swatch, and a palette button. Each item can be enabled and colored independently. Totems default to a strong yellow highlight.

The saved profile stores a map from namespaced item id to RGB color. Missing or invalid legacy data is normalized. Inventory rendering looks up the current stack id in this map and applies that item's RGB color with the shared opacity.

## Main navigation icons

Every Resource Builder main tab gets a small code-rendered pixel icon. Icons use the same muted/accent palette as the current clean UI and do not require texture assets. Labels remain visible and tab widths reserve the same icon space consistently.

## Animated textures

Built-in styles preserve vanilla `.png.mcmeta` files. Imported folder and ZIP packs preserve matching `.png.mcmeta` files in the selected variant and the generated/exported Studio pack. A regression check must cover this pairing so animated textures cannot silently become static.

## Verification

Compile the 26.2 mod, run non-launching checks for page removal, item highlight behavior, tab icon coverage, and `.mcmeta` preservation, then build the distributable JAR. Do not run any Gradle Minecraft client task.
