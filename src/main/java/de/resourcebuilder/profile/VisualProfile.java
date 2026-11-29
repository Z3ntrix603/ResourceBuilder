package de.resourcebuilder.profile;

import java.util.LinkedHashMap;
import java.util.Map;

public final class VisualProfile {
  public int finisherColor = 0x78e6ef;
  public Map<String, Integer> inventoryHighlightColors = defaultInventoryHighlights();
  public double inventoryHighlightOpacity = .35;

  public VisualProfile normalized() {
    inventoryHighlightOpacity = clamp(inventoryHighlightOpacity, 0, 1);
    finisherColor = rgb(finisherColor);
    if (inventoryHighlightColors == null) inventoryHighlightColors = defaultInventoryHighlights();
    var normalized = new LinkedHashMap<String, Integer>();
    inventoryHighlightColors.forEach(
        (item, color) -> {
          if (item != null && !item.isBlank() && color != null) normalized.put(item, rgb(color));
        });
    inventoryHighlightColors = normalized;
    return this;
  }

  public static LinkedHashMap<String, Integer> defaultInventoryHighlights() {
    var colors = new LinkedHashMap<String, Integer>();
    colors.put("minecraft:totem_of_undying", 0xffca62);
    colors.put("minecraft:end_crystal", 0x62d9ff);
    colors.put("minecraft:enchanted_golden_apple", 0xff78c8);
    colors.put("minecraft:mace", 0xb48cff);
    return colors;
  }

  private static double clamp(double value, double min, double max) {
    return Double.isFinite(value) ? Math.clamp(value, min, max) : min;
  }

  private static int rgb(int value) {
    return value & 0xffffff;
  }
}
