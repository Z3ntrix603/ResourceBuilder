# Natural Blocks Tab Design

## Intent

Give natural world textures their own Resource Builder tab so Stone, Grass, Dirt, and other important blocks can be styled independently instead of changing as one combined pack.

## Design

- Add a normal `Natural Blocks` studio tab using the existing category sidebar and style gallery.
- Replace the combined `BLOCKS` category with independent categories for Stone, Grass, Dirt, Cobblestone, Deepslate, Sand, Gravel, Oak Log, Oak Leaves, Coal Ore, Iron Ore, Copper Ore, Gold Ore, Redstone Ore, Lapis Ore, Diamond Ore, Emerald Ore, Netherrack, Nether Quartz Ore, and End Stone.
- Grass owns top, side, and overlay textures; logs own side and top textures; ore categories own both normal and deepslate variants where Minecraft provides both.
- Keep old `BLOCKS` selections retired so stale profiles do not break.
- Reuse the existing lazy-generated styles, favorites, previews, live pack, profile, and export systems.
- Add a first-person `Totem faces you` setting that counter-rotates the vanilla hand pose so the Totem front points toward the player.
- Implement only Minecraft 26.2 for this release and do not launch Minecraft during verification.

## Approach

Use separate `PvPItem` categories routed to one new `StudioTab.NATURAL`. A custom screen was rejected because it would duplicate the existing gallery and scrolling behavior; keeping one combined category was rejected because it cannot satisfy independent selection.

