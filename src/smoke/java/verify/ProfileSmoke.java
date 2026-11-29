package verify;

import de.resourcebuilder.StudioSettings;
import de.resourcebuilder.profile.ShareCode;
import de.resourcebuilder.profile.VisualProfile;

final class ProfileSmoke {
  static void run() {
    defaultsAreSafe();
    valuesRoundTrip();
    invalidInputIsAtomic();
    oversizedInputIsRejected();
    totemPoseDefaultsToVanilla();
  }

  private static void defaultsAreSafe() {
    VisualProfile defaults = new VisualProfile().normalized();
    if (defaults.inventoryHighlightOpacity != .35 || defaults.finisherColor != 0x78e6ef)
      throw new AssertionError("Unsafe v3 defaults");
    if (defaults.inventoryHighlightColors.get("minecraft:totem_of_undying") == null
        || defaults.inventoryHighlightColors.get("minecraft:totem_of_undying") != 0xffca62)
      throw new AssertionError("Totem must have an individual yellow highlight by default");
  }

  private static void valuesRoundTrip() {
    StudioSettings source = new StudioSettings();
    source.visual.finisherColor = 0x12abef;
    source.visual.inventoryHighlightOpacity = .72;
    source.visual.inventoryHighlightColors.put("minecraft:ender_pearl", 0x123456);
    StudioSettings target = new StudioSettings();
    if (!ShareCode.apply(ShareCode.encode(source), target))
      throw new AssertionError("Valid share code rejected");
    if (target.visual.finisherColor != 0x12abef
        || target.visual.inventoryHighlightOpacity != .72
        || target.visual.inventoryHighlightColors.get("minecraft:ender_pearl") != 0x123456)
      throw new AssertionError("Share code changed values");
  }

  private static void invalidInputIsAtomic() {
    StudioSettings target = new StudioSettings();
    target.visual.inventoryHighlightOpacity = .75;
    if (ShareCode.apply("RB3:not-base64", target))
      throw new AssertionError("Malformed share code accepted");
    if (target.visual.inventoryHighlightOpacity != .75)
      throw new AssertionError("Malformed share code mutated settings");
  }

  private static void oversizedInputIsRejected() {
    StudioSettings target = new StudioSettings();
    if (ShareCode.apply("RB3:" + "A".repeat(70_000), target))
      throw new AssertionError("Oversized share code accepted");
  }

  private static void totemPoseDefaultsToVanilla() {
    try {
      var field = StudioSettings.class.getField("totemFacesPlayer");
      if (field.getBoolean(new StudioSettings()))
        throw new AssertionError("Totem facing must default to Vanilla");
    } catch (ReflectiveOperationException error) {
      throw new AssertionError("Totem facing setting is missing", error);
    }
  }
}
