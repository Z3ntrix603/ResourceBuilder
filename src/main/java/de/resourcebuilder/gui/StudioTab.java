package de.resourcebuilder.gui;

import de.resourcebuilder.category.PvPItem;

enum StudioTab {
  ITEMS("Items", PvPItem.CRYSTALS, Icon.ITEM),
  ARMOR("Armor", PvPItem.DIAMOND_ARMOR, Icon.ARMOR),
  NATURAL("Natural Blocks", PvPItem.STONE, Icon.BLOCK),
  HOTBAR("Hotbar", PvPItem.HUD, Icon.HOTBAR),
  VITALS("Vitals", PvPItem.HEARTS, Icon.HEART),
  SKY("Sky", PvPItem.SKY, Icon.SKY),
  FONT("Font", PvPItem.FONT, Icon.FONT),
  CROSSHAIR("Crosshair", PvPItem.CROSSHAIR, Icon.CROSSHAIR),
  EFFECTS("Effects", PvPItem.CRIT_PARTICLES, Icon.SPARK),
  KILLS("Kill Effects", null, Icon.LIGHTNING),
  SOUNDS("Sounds", PvPItem.SOUND_MACE, Icon.SOUND);

  final String label;
  final PvPItem first;
  final Icon icon;

  StudioTab(String label, PvPItem first, Icon icon) {
    this.label = label;
    this.first = first;
    this.icon = icon;
  }

  enum Icon { ITEM, ARMOR, BLOCK, HOTBAR, HEART, SKY, FONT, CROSSHAIR, SPARK, LIGHTNING, SOUND }

  boolean hasSidebar() {
    return this == ITEMS || this == ARMOR || this == NATURAL || this == HOTBAR || this == VITALS || this == EFFECTS || this == SOUNDS;
  }

  static StudioTab of(PvPItem item) {
    if (item.isSound()) return SOUNDS;
    if (item.isNaturalBlock()) return NATURAL;
    return switch (item) {
      case DIAMOND_ARMOR, NETHERITE_ARMOR, ELYTRA, SHIELD -> ARMOR;
      case SKY -> SKY;
      case HUD, INVENTORY -> HOTBAR;
      case HEARTS, HUNGER, XP_BAR -> VITALS;
      case CROSSHAIR -> CROSSHAIR;
      case FONT -> FONT;
      case CRIT_PARTICLES, CRYSTAL_EXPLOSION, TOTEM_POPS, FIRE -> EFFECTS;
      default -> ITEMS;
    };
  }
}
