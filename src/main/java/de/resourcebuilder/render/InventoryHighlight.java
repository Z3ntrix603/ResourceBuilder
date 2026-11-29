package de.resourcebuilder.render;

import de.resourcebuilder.profile.VisualProfile;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;

public final class InventoryHighlight {
  private InventoryHighlight() {}

  public static Integer colorFor(ItemStack stack, VisualProfile profile) {
    if (stack.isEmpty()) return null;
    String id = BuiltInRegistries.ITEM.getKey(stack.getItem()).toString();
    return colorForId(id, profile);
  }

  public static Integer colorForId(String id, VisualProfile profile) {
    if (profile == null || profile.inventoryHighlightColors == null) return null;
    return profile.inventoryHighlightColors.get(id);
  }
}
