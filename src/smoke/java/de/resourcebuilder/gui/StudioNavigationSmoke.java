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
  }
}
