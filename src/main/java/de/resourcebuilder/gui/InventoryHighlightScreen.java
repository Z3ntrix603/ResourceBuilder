package de.resourcebuilder.gui;

import static de.resourcebuilder.StudioSettings.S;

import de.resourcebuilder.profile.VisualProfile;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

final class InventoryHighlightScreen extends StudioScreen {
  private final Screen back;
  private final List<StudioButton> rowButtons = new ArrayList<>();
  private List<Item> filtered = List.of();
  private EditBox search;
  private String query = "";
  private int left, right, listTop, rows, offset;

  InventoryHighlightScreen(Screen back) {
    super(Component.literal("Inventory highlights"));
    this.back = back;
  }

  @Override
  protected void init() {
    int panel = Math.min(width - 12, 620);
    left = (width - panel) / 2;
    right = left + panel;
    listTop = 82;
    rows = Math.max(1, (height - listTop - 13) / 22);

    addRenderableWidget(new StudioButton(left + 6, 10, 58, 18, "Back", this::onClose));
    addRenderableWidget(
        new StudioButton(
            right - 75,
            10,
            69,
            18,
            "Defaults",
            () -> {
              S.visual.inventoryHighlightColors = VisualProfile.defaultInventoryHighlights();
              S.visual.inventoryHighlightOpacity = .35;
              S.save();
              rebuildWidgets();
            }));
    addRenderableWidget(
        new StudioSlider(
            left + 6,
            37,
            Math.max(110, panel / 2 - 10),
            "Opacity",
            S.visual.inventoryHighlightOpacity,
            0,
            1,
            value -> {
              S.visual.inventoryHighlightOpacity = value;
              S.save();
            }));

    search =
        new EditBox(
            font,
            left + panel / 2 + 3,
            38,
            Math.max(80, panel / 2 - 9),
            16,
            Component.literal("Find item"));
    search.setValue(query);
    search.setHint(Component.literal("Find any item …").withColor(TextureStudioScreen.MUTED & 0xffffff));
    search.setResponder(
        value -> {
          query = value;
          offset = 0;
          refreshRows();
        });
    addRenderableWidget(search);
    refreshRows();
  }

  private void refreshRows() {
    rowButtons.forEach(this::removeWidget);
    rowButtons.clear();
    String needle = query.toLowerCase(Locale.ROOT);
    filtered =
        BuiltInRegistries.ITEM.stream()
            .filter(item -> item != Items.AIR)
            .filter(
                item -> {
                  String id = BuiltInRegistries.ITEM.getKey(item).toString();
                  String name = item.getDefaultInstance().getHoverName().getString();
                  return id.contains(needle) || name.toLowerCase(Locale.ROOT).contains(needle);
                })
            .sorted(Comparator.comparing(item -> BuiltInRegistries.ITEM.getKey(item).toString()))
            .toList();
    offset = Math.clamp(offset, 0, Math.max(0, filtered.size() - rows));

    for (int i = 0; i < rows && offset + i < filtered.size(); i++) {
      Item item = filtered.get(offset + i);
      String id = BuiltInRegistries.ITEM.getKey(item).toString();
      int y = listTop + i * 22;
      Integer color = S.visual.inventoryHighlightColors.get(id);
      var toggle =
          new StudioButton(
              right - 148,
              y + 1,
              45,
              18,
              color == null ? "Off" : "On",
              () -> {
                if (S.visual.inventoryHighlightColors.remove(id) == null)
                  S.visual.inventoryHighlightColors.put(id, defaultColor(id));
                S.save();
                refreshRows();
              });
      var colorButton =
          new StudioButton(
              right - 98,
              y + 1,
              91,
              18,
              color == null ? "No color" : "#" + String.format("%06X", color),
              () -> {
                int current =
                    S.visual.inventoryHighlightColors.getOrDefault(id, defaultColor(id));
                int next = StudioColorButton.PALETTE[0];
                for (int p = 0; p < StudioColorButton.PALETTE.length; p++)
                  if (StudioColorButton.PALETTE[p] == current)
                    next = StudioColorButton.PALETTE[(p + 1) % StudioColorButton.PALETTE.length];
                S.visual.inventoryHighlightColors.put(id, next);
                S.save();
                refreshRows();
              });
      colorButton.active = color != null;
      rowButtons.add(toggle);
      rowButtons.add(colorButton);
      addRenderableWidget(toggle);
      addRenderableWidget(colorButton);
    }
  }

  private static int defaultColor(String id) {
    return VisualProfile.defaultInventoryHighlights().getOrDefault(id, 0xffca62);
  }

  @Override
  public boolean mouseScrolled(double x, double y, double horizontal, double vertical) {
    if (y < listTop) return false;
    offset =
        Math.clamp(
            offset - (int) Math.signum(vertical), 0, Math.max(0, filtered.size() - rows));
    refreshRows();
    return true;
  }

  @Override
  public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float dt) {
    rounded(g, left, 5, right, height - 5, 8, 0xec192227);
    g.text(font, "Inventory highlights", left + 72, 16, TextureStudioScreen.TEXT, false);
    g.text(
        font,
        "Choose every item separately. Colors are shown behind slots.",
        left + 7,
        64,
        TextureStudioScreen.MUTED,
        false);
    for (int i = 0; i < rows && offset + i < filtered.size(); i++) {
      Item item = filtered.get(offset + i);
      String id = BuiltInRegistries.ITEM.getKey(item).toString();
      int y = listTop + i * 22;
      Integer color = S.visual.inventoryHighlightColors.get(id);
      rounded(g, left + 6, y, right - 6, y + 20, 4, i % 2 == 0 ? 0x54233137 : 0x38233137);
      if (color != null) {
        int alpha = (int) Math.round(S.visual.inventoryHighlightOpacity * 255);
        g.fill(left + 9, y + 2, left + 27, y + 20, alpha << 24 | color);
      }
      if (minecraft.level != null) g.fakeItem(item.getDefaultInstance(), left + 10, y + 2);
      String name = item.getDefaultInstance().getHoverName().getString();
      name = font.plainSubstrByWidth(name, Math.max(20, right - left - 190));
      g.text(font, name, left + 32, y + 6, TextureStudioScreen.TEXT, false);
      if (color != null) g.fill(right - 155, y + 6, right - 151, y + 15, 0xff000000 | color);
    }
    if (filtered.isEmpty())
      g.text(font, "No matching items", left + 10, listTop + 8, TextureStudioScreen.MUTED, false);
    super.extractRenderState(g, mx, my, dt);
  }

  @Override
  public void onClose() {
    S.save();
    minecraft.setScreenAndShow(back);
  }

  @Override
  public boolean isPauseScreen() {
    return S.pauseMenu;
  }
}
