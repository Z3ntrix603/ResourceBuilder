# Remove Visual Experiments Design

## Intent

Return Resource Builder to a focused resource-pack builder by removing the experimental Mace FX, Visuals, 3D Sets, and custom studio/menu background systems from both supported Minecraft versions.

## Scope

- Remove the `Mace FX`, `Visuals`, and `3D Sets` navigation entries and their screens/cards.
- Remove runtime hooks, render layers, models, mixins, settings, smoke checks, and bundled assets used only by those features.
- Remove custom background selection/import and custom image rendering; studio screens retain Minecraft's normal blurred menu background.
- Keep normal mace item textures, mace sounds, kill effects, HUD styles, packs, and all unrelated builder features.
- Build and publish Minecraft 26.2 and 1.21.11 from the same functional scope.

## Approach

Perform a real dependency-aware deletion instead of hiding buttons. This prevents dormant render hooks and models from continuing to affect performance or visuals.

