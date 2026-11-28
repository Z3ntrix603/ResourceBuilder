# Natural Blocks Tab Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Add an independent Natural Blocks gallery and a first-person Totem-facing option.

**Architecture:** Model each independently selectable block family as a normal `PvPItem`, route those categories to `StudioTab.NATURAL`, and reuse the existing lazy style generation and live resource-pack pipeline.

**Tech Stack:** Java, Fabric, Gradle, Minecraft 26.2

**Spec:** `docs/superpowers/specs/2026-11-28-natural-blocks-tab-design.md`

## Global Constraints

- Each listed block family must be independently selectable.
- Existing resource-pack galleries and normal mace textures/sounds remain unchanged.
- Do not launch Minecraft for verification.
- Ship only Minecraft 26.2 in this iteration.

## Review Focus

- Multi-texture block families apply every required face together.
- Ore selections include their deepslate variants.
- External packs are classified into the new categories.
- The category sidebar remains scrollable with twenty groups.
- Old combined `BLOCKS` profile entries do not break loading.
- The Totem rotation applies only in first person and only to Totems.

---

### Task 1: Add independent block categories and gallery routing

**Files:**
- Modify: `src/main/java/de/resourcebuilder/category/PvPItem.java`
- Modify: `src/main/java/de/resourcebuilder/gui/StudioTab.java`
- Modify: `src/main/java/de/resourcebuilder/gui/ModelPreview.java`
- Modify: `src/main/java/de/resourcebuilder/pack/StyleAssets.java`
- Modify: `src/main/resources/assets/resourcebuilder/catalog.json`
- Test: `src/smoke/java/verify/InventoryBlocksSmoke.java`
- Test: `src/smoke/java/de/resourcebuilder/gui/StudioNavigationSmoke.java`

- [ ] Add smoke expectations for the Natural Blocks tab and independent catalogs.
- [ ] Add the twenty block-family enum categories and retire `BLOCKS`.
- [ ] Route all natural categories to the tab and render cube previews.
- [ ] Split catalog textures and provide 48 lazy styles per category.
- [ ] Compile smoke sources and build 26.2 without launching Minecraft.
- [ ] Commit the feature.

### Task 2: Add the Totem-facing hand option

**Files:**
- Modify: `src/main/java/de/resourcebuilder/StudioSettings.java`
- Modify: `src/main/java/de/resourcebuilder/gui/SettingsScreen.java`
- Modify: `src/main/java/de/resourcebuilder/mixin/StudioRenderMixins.java`
- Test: `src/smoke/java/verify/ProfileSmoke.java`

- [ ] Add a settings smoke expectation before implementation.
- [ ] Add the saved boolean and the Item Position toggle.
- [ ] Counter-rotate Totems only in first-person hand rendering.
- [ ] Build 26.2 without launching Minecraft.
- [ ] Push 26.2 to `main`; leave the 1.21.11 branch unchanged.

