package de.resourcebuilder.pack;

public final class RetiredBlocksSmoke {
  private RetiredBlocksSmoke() {}

  public static void run() {
    if (!LivePackManager.isRetiredTexture(
        "assets/minecraft/textures/block/grass_block_top.png"))
      throw new AssertionError("Old combined natural block textures are not retired");
    if (LivePackManager.isRetiredTexture(
        "assets/minecraft/textures/item/diamond_sword.png"))
      throw new AssertionError("Unrelated textures must survive natural block migration");
  }
}
