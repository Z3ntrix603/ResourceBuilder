# Remove Visual Experiments Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Remove Mace FX, Visuals, 3D Sets, and custom backgrounds without disturbing the remaining resource-pack builder.

**Architecture:** Delete each feature at its navigation, UI, runtime, mixin, settings, asset, and smoke-test boundaries. Preserve normal mace resource-pack categories and Minecraft's standard menu blur.

**Tech Stack:** Java, Fabric, Gradle, Minecraft 26.2 and 1.21.11

**Spec:** `docs/superpowers/specs/2026-11-28-remove-visual-experiments-design.md`

## Global Constraints

- Keep normal mace item textures and mace sounds.
- Keep kill effects and all unrelated builder tabs.
- Apply the same functional removal to Minecraft 26.2 and 1.21.11.

## Review Focus

- Studio navigation must not expose removed pages.
- Removed render hooks must not remain active.
- Studio screens must still open with Minecraft's normal background blur.
- Remaining Kill Effects cards must still compile and navigate.
- Both supported versions must assemble successfully.

---

### Task 1: Remove navigation and feature implementations

**Files:**
- Modify: `src/main/java/de/resourcebuilder/gui/StudioTab.java`
- Modify: `src/main/java/de/resourcebuilder/gui/TextureStudioScreen.java`
- Modify: `src/main/java/de/resourcebuilder/gui/StudioScreen.java`
- Modify: `src/main/java/de/resourcebuilder/gui/SettingsScreen.java`
- Modify: `src/main/java/de/resourcebuilder/ResourceBuilderMod.java`
- Modify: `src/main/java/de/resourcebuilder/mixin/KillEffectMixins.java`
- Modify: `src/main/java/de/resourcebuilder/mixin/StudioRenderMixins.java`
- Delete: feature-only UI, render, equipment, model, and background files/assets
- Test: `src/smoke/java/de/resourcebuilder/gui/StudioNavigationSmoke.java`

- [ ] Write a smoke assertion that the public studio navigation excludes `MACE`, `VISUALS`, and `SETS`.
- [ ] Run it against the current code and observe the expected failure.
- [ ] Remove the feature code, settings, mixin registrations, and assets.
- [ ] Compile smoke sources and assemble 26.2.
- [ ] Commit the removal.

### Task 2: Port the removal to Minecraft 1.21.11

**Files:**
- Modify/delete the equivalent files in the 1.21.11 worktree.

- [ ] Apply the 26.2 removal while preserving 1.21.11 rendering APIs.
- [ ] Compile smoke sources and assemble 1.21.11.
- [ ] Commit and push both supported branches.

