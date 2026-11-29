package de.resourcebuilder.pack;

import de.resourcebuilder.category.PvPItem;
import java.util.LinkedHashMap;

public final class AnimationMetadataSmoke {
  private AnimationMetadataSmoke() {}

  public static void run() {
    String png = "assets/minecraft/textures/item/end_crystal.png";
    String metadata = png + ".mcmeta";
    if (!LivePackManager.assetIndexPath(metadata).equals(png))
      throw new AssertionError("Animated texture metadata is not paired with its PNG");

    var files = new LinkedHashMap<String, byte[]>();
    files.put(png, new byte[] {1});
    files.put(metadata, new byte[] {2});
    var imported = TextureVariant.imported(PvPItem.CRYSTALS, "Animated", files);
    if (!imported.files().containsKey(metadata))
      throw new AssertionError("Imported variants drop texture animation metadata");
  }
}
