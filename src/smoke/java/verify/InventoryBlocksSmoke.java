package verify;

import de.resourcebuilder.category.PvPItem;
import de.resourcebuilder.render.InventoryHighlight;

final class InventoryBlocksSmoke {
  static void run() {
    if (!PvPItem.INVENTORY.getPrimaryTexturePath().equals("gui/container/inventory"))
      throw new AssertionError("Inventory texture group is missing");
    var catalog = de.resourcebuilder.pack.StyleAssets.CATALOG;
    var groups =
        java.util.Set.of(
            "STONE", "GRASS", "DIRT", "COBBLESTONE", "DEEPSLATE", "SAND", "GRAVEL",
            "OAK_LOG", "OAK_LEAVES", "COAL_ORE", "IRON_ORE", "COPPER_ORE", "GOLD_ORE",
            "REDSTONE_ORE", "LAPIS_ORE", "DIAMOND_ORE", "EMERALD_ORE", "NETHERRACK",
            "QUARTZ_ORE", "END_STONE");
    if (!catalog.keySet().containsAll(groups))
      throw new AssertionError("Independent natural block groups are missing");
    for (String group : groups) {
      var item = PvPItem.valueOf(group);
      if (!item.isNaturalBlock() || de.resourcebuilder.pack.StyleAssets.count(item) != 48)
        throw new AssertionError("Natural block styles are incomplete: " + group);
    }
    java.util.Map<String, java.util.List<String>> required =
        java.util.Map.ofEntries(
            java.util.Map.entry("STONE", java.util.List.of("block/stone")),
            java.util.Map.entry("GRASS", java.util.List.of("block/grass_block_top", "block/grass_block_side", "block/grass_block_side_overlay")),
            java.util.Map.entry("DIRT", java.util.List.of("block/dirt")),
            java.util.Map.entry("COBBLESTONE", java.util.List.of("block/cobblestone")),
            java.util.Map.entry("DEEPSLATE", java.util.List.of("block/deepslate")),
            java.util.Map.entry("SAND", java.util.List.of("block/sand")),
            java.util.Map.entry("GRAVEL", java.util.List.of("block/gravel")),
            java.util.Map.entry("OAK_LOG", java.util.List.of("block/oak_log", "block/oak_log_top")),
            java.util.Map.entry("OAK_LEAVES", java.util.List.of("block/oak_leaves")),
            java.util.Map.entry("DIAMOND_ORE", java.util.List.of("block/diamond_ore", "block/deepslate_diamond_ore")),
            java.util.Map.entry("NETHERRACK", java.util.List.of("block/netherrack")),
            java.util.Map.entry("QUARTZ_ORE", java.util.List.of("block/nether_quartz_ore")),
            java.util.Map.entry("END_STONE", java.util.List.of("block/end_stone")));
    required.forEach(
        (group, textures) -> {
          String[] actual = catalog.get(group);
          if (actual == null || !java.util.List.of(actual).containsAll(textures))
            throw new AssertionError("Natural block group is incomplete: " + group);
        });
    var profile = new de.resourcebuilder.profile.VisualProfile().normalized();
    if (InventoryHighlight.colorForId("minecraft:totem_of_undying", profile) == null
        || InventoryHighlight.colorForId("minecraft:cobblestone", profile) != null)
      throw new AssertionError("Inventory highlight item filter failed");
  }
}
