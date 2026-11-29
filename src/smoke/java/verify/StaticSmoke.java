package verify;

import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;

/** Fast contracts that run without creating a Minecraft client or opening a window. */
public final class StaticSmoke {
  private StaticSmoke() {}

  public static void main(String[] args) {
    SharedConstants.tryDetectVersion();
    Bootstrap.bootStrap();
    de.resourcebuilder.gui.StudioNavigationSmoke.run();
    de.resourcebuilder.pack.RetiredBlocksSmoke.run();
    de.resourcebuilder.pack.AnimationMetadataSmoke.run();
    ProfileSmoke.run();
    InventoryBlocksSmoke.run();
    System.out.println("Resource Builder static smoke checks passed.");
  }
}
