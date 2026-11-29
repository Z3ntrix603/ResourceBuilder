package de.resourcebuilder.gui;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public final class StudioNavigationSmoke {
  private StudioNavigationSmoke() {}

  public static void run() {
    Set<String> tabs =
        Arrays.stream(StudioTab.values()).map(tab -> tab.name()).collect(Collectors.toSet());
    for (String removed : Set.of("MACE", "VISUALS", "SETS")) {
      if (tabs.contains(removed)) {
        throw new AssertionError("Removed studio tab is still visible: " + removed);
      }
    }
    if (!tabs.contains("NATURAL")) throw new AssertionError("Natural Blocks tab is missing");
    for (StudioTab tab : StudioTab.values()) {
      if (tab.icon == null) throw new AssertionError("Main tab has no icon: " + tab);
    }
    for (String removed :
        Set.of("Crystal glow", "Ground items", "Enchant glint", "Zoom", "Controls", "Window")) {
      if (Arrays.asList(SettingsScreen.PAGES).contains(removed))
        throw new AssertionError("Removed Settings page is still visible: " + removed);
    }
    for (String group : Set.of("STONE", "GRASS", "DIRT", "DEEPSLATE", "DIAMOND_ORE", "OAK_LOG")) {
      var item = de.resourcebuilder.category.PvPItem.valueOf(group);
      if (StudioTab.of(item) != StudioTab.valueOf("NATURAL"))
        throw new AssertionError("Natural block is routed to the wrong tab: " + group);
    }
  }
}
