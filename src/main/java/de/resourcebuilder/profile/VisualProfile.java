package de.resourcebuilder.profile;

public final class VisualProfile {
  public int finisherColor = 0x78e6ef;
  public boolean inventoryHighlight = true;
  public int inventoryHighlightColor = 0x64e6b5;
  public double inventoryHighlightOpacity = .35;

  public VisualProfile normalized() {
    inventoryHighlightOpacity = clamp(inventoryHighlightOpacity, 0, 1);
    finisherColor = rgb(finisherColor);
    inventoryHighlightColor = rgb(inventoryHighlightColor);
    return this;
  }

  private static double clamp(double value, double min, double max) {
    return Double.isFinite(value) ? Math.clamp(value, min, max) : min;
  }

  private static int rgb(int value) {
    return value & 0xffffff;
  }
}
