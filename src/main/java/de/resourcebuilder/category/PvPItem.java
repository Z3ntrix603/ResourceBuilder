package de.resourcebuilder.category;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.Set;

public enum PvPItem {
    CRYSTALS("Crystals", "item/end_crystal"),
    RESPAWN_ANCHOR("Respawn Anchor", "block/respawn_anchor_top_off"),
    GLOWSTONE("Glowstone", "block/glowstone"),
    OBSIDIAN("Obsidian", "block/obsidian"),
    CRYING_OBSIDIAN("Crying Obsidian", "block/crying_obsidian"),
    TOTEM("Totem of Undying", "item/totem_of_undying"),
    GOLDEN_APPLE("Golden Apple", "item/golden_apple"),
    ENCHANTED_GOLDEN_APPLE("Enchanted Gapple", "item/enchanted_golden_apple"),
    ENDER_PEARL("Ender Pearl", "item/ender_pearl"),
    COBWEB("Cobweb", "block/cobweb"),
    TNT("TNT", "block/tnt_side"),
    FIRE("Fire", "block/fire_0"),
    WIND_CHARGE("Wind Charge", "item/wind_charge"),
    FIREWORK_ROCKET("Rockets", "item/firework_rocket"),
    SHIELD("Shield", "entity/shield/shield_base_nopattern"),
    DIAMOND_SWORD("Diamond Sword", "item/diamond_sword"),
    NETHERITE_SWORD("Netherite Sword", "item/netherite_sword"),
    MACE("Mace", "item/mace"),
    DIAMOND_AXE("Diamond Axe", "item/diamond_axe"),
    NETHERITE_AXE("Netherite Axe", "item/netherite_axe"),
    DIAMOND_PICKAXE("Diamond Pickaxe", "item/diamond_pickaxe"),
    NETHERITE_PICKAXE("Netherite Pickaxe", "item/netherite_pickaxe"),
    BOW("Bow", "item/bow"),
    CROSSBOW("Crossbow", "item/crossbow_standby"),
    POTION("Potion", "item/potion"),
    SPLASH_POTION("Splash Potion", "item/splash_potion"),
    DIAMOND_ARMOR("Diamond Armor", "item/diamond_chestplate"),
    NETHERITE_ARMOR("Netherite Armor", "item/netherite_chestplate"),
    ELYTRA("Elytra", "item/elytra"),
    CRIT_PARTICLES("Crit Particles", "particle/critical_hit"),
    CRYSTAL_EXPLOSION("Crystal Explosion", "particle/explosion_0"),
    TOTEM_POPS("Totem Pop", "particle/glitter_0"),
    STONE("Stone", "block/stone"),
    GRASS("Grass Block", "block/grass_block_top"),
    DIRT("Dirt", "block/dirt"),
    COBBLESTONE("Cobblestone", "block/cobblestone"),
    DEEPSLATE("Deepslate", "block/deepslate"),
    SAND("Sand", "block/sand"),
    GRAVEL("Gravel", "block/gravel"),
    OAK_LOG("Oak Log", "block/oak_log"),
    OAK_LEAVES("Oak Leaves", "block/oak_leaves"),
    COAL_ORE("Coal Ore", "block/coal_ore"),
    IRON_ORE("Iron Ore", "block/iron_ore"),
    COPPER_ORE("Copper Ore", "block/copper_ore"),
    GOLD_ORE("Gold Ore", "block/gold_ore"),
    REDSTONE_ORE("Redstone Ore", "block/redstone_ore"),
    LAPIS_ORE("Lapis Ore", "block/lapis_ore"),
    DIAMOND_ORE("Diamond Ore", "block/diamond_ore"),
    EMERALD_ORE("Emerald Ore", "block/emerald_ore"),
    NETHERRACK("Netherrack", "block/netherrack"),
    QUARTZ_ORE("Nether Quartz Ore", "block/nether_quartz_ore"),
    END_STONE("End Stone", "block/end_stone"),
    XP("XP Bottle", "item/experience_bottle"),
    SHOVEL("Diamond Shovel", "item/diamond_shovel"),
    SPEAR("Spear", "item/netherite_spear"),
    TRIDENT("Trident", "item/trident"),
    HUD("Hotbar", "gui/sprites/hud/hotbar"),
    INVENTORY("Inventory", "gui/container/inventory"),
    HEARTS("Hearts", "gui/sprites/hud/heart/full"),
    HUNGER("Hunger", "gui/sprites/hud/food_full"),
    XP_BAR("XP Bar", "gui/sprites/hud/experience_bar_progress"),
    CROSSHAIR("Crosshair", "gui/sprites/hud/crosshair"),
    FONT("Font", "font/ascii"),
    SKY("Sky", "environment/end_sky"),
    SOUND_PEARL("Pearl Throw", "entity.ender_pearl.throw", true),
    SOUND_XP("XP Bottle", "entity.experience_bottle.throw", true),
    SOUND_BOW("Bow Shot", "entity.arrow.shoot", true),
    SOUND_SHIELD("Shield Block", "item.shield.block", true),
    SOUND_ANCHOR("Anchor Charge", "block.respawn_anchor.charge", true),
    SOUND_ARMOR("Equip Armor", "item.armor.equip_diamond", true),
    SOUND_HURT("Player Hurt", "entity.player.hurt", true),
    SOUND_MACE("Mace Hits Sound", "sounds/item/mace", true),
    SOUND_CRYSTAL("Crystal Blow Sound", "sounds/random/explode", true),
    SOUND_SWORD("Sword Hits Sound", "sounds/entity/player/attack", true),
    SOUND_EAT("Golden Apple Eating Sound", "sounds/random/eat", true),
    SOUND_TOTEM("Totem Pop Sound", "sounds/item/totem", true);

    public static final Set<String> RETIRED =
            Set.of("BOOK", "CHEST", "FRAME", "IRON_ARMOR", "GOLD_ARMOR", "BLOCKS");

    public static final Set<PvPItem> NATURAL_BLOCKS =
            Set.of(
                    STONE, GRASS, DIRT, COBBLESTONE, DEEPSLATE, SAND, GRAVEL,
                    OAK_LOG, OAK_LEAVES, COAL_ORE, IRON_ORE, COPPER_ORE, GOLD_ORE,
                    REDSTONE_ORE, LAPIS_ORE, DIAMOND_ORE, EMERALD_ORE, NETHERRACK,
                    QUARTZ_ORE, END_STONE);

    private final String displayName;
    private final String primaryTexturePath;
    private final boolean sound;

    PvPItem(String displayName, String primaryTexturePath) {
        this(displayName, primaryTexturePath, false);
    }

    PvPItem(String displayName, String primaryTexturePath, boolean sound) {
        this.displayName = displayName;
        this.primaryTexturePath = primaryTexturePath;
        this.sound = sound;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getPrimaryTexturePath() {
        return primaryTexturePath;
    }

    public boolean isSound() {
        return sound;
    }

    public boolean isNaturalBlock() {
        return NATURAL_BLOCKS.contains(this);
    }

    public ItemStack getItemStack() {
        return switch (this) {
            case CRYSTALS -> Items.END_CRYSTAL.getDefaultInstance();
            case RESPAWN_ANCHOR -> Items.RESPAWN_ANCHOR.getDefaultInstance();
            case GLOWSTONE -> Items.GLOWSTONE.getDefaultInstance();
            case OBSIDIAN -> Items.OBSIDIAN.getDefaultInstance();
            case CRYING_OBSIDIAN -> Items.CRYING_OBSIDIAN.getDefaultInstance();
            case TOTEM -> Items.TOTEM_OF_UNDYING.getDefaultInstance();
            case GOLDEN_APPLE -> Items.GOLDEN_APPLE.getDefaultInstance();
            case ENCHANTED_GOLDEN_APPLE -> Items.ENCHANTED_GOLDEN_APPLE.getDefaultInstance();
            case ENDER_PEARL -> Items.ENDER_PEARL.getDefaultInstance();
            case COBWEB -> Items.COBWEB.getDefaultInstance();
            case TNT -> Items.TNT.getDefaultInstance();
            case FIRE -> Items.FIRE_CHARGE.getDefaultInstance();
            case WIND_CHARGE -> Items.WIND_CHARGE.getDefaultInstance();
            case FIREWORK_ROCKET -> Items.FIREWORK_ROCKET.getDefaultInstance();
            case SHIELD -> Items.SHIELD.getDefaultInstance();
            case DIAMOND_SWORD -> Items.DIAMOND_SWORD.getDefaultInstance();
            case NETHERITE_SWORD -> Items.NETHERITE_SWORD.getDefaultInstance();
            case MACE -> Items.MACE.getDefaultInstance();
            case DIAMOND_AXE -> Items.DIAMOND_AXE.getDefaultInstance();
            case NETHERITE_AXE -> Items.NETHERITE_AXE.getDefaultInstance();
            case DIAMOND_PICKAXE -> Items.DIAMOND_PICKAXE.getDefaultInstance();
            case NETHERITE_PICKAXE -> Items.NETHERITE_PICKAXE.getDefaultInstance();
            case BOW -> Items.BOW.getDefaultInstance();
            case CROSSBOW -> Items.CROSSBOW.getDefaultInstance();
            case POTION -> Items.POTION.getDefaultInstance();
            case SPLASH_POTION -> Items.SPLASH_POTION.getDefaultInstance();
            case DIAMOND_ARMOR -> Items.DIAMOND_CHESTPLATE.getDefaultInstance();
            case NETHERITE_ARMOR -> Items.NETHERITE_CHESTPLATE.getDefaultInstance();
            case ELYTRA -> Items.ELYTRA.getDefaultInstance();
            case CRIT_PARTICLES -> Items.NETHERITE_SWORD.getDefaultInstance();
            case CRYSTAL_EXPLOSION -> Items.TNT.getDefaultInstance();
            case TOTEM_POPS -> Items.TOTEM_OF_UNDYING.getDefaultInstance();
            case STONE -> Items.STONE.getDefaultInstance();
            case GRASS -> Items.GRASS_BLOCK.getDefaultInstance();
            case DIRT -> Items.DIRT.getDefaultInstance();
            case COBBLESTONE -> Items.COBBLESTONE.getDefaultInstance();
            case DEEPSLATE -> Items.DEEPSLATE.getDefaultInstance();
            case SAND -> Items.SAND.getDefaultInstance();
            case GRAVEL -> Items.GRAVEL.getDefaultInstance();
            case OAK_LOG -> Items.OAK_LOG.getDefaultInstance();
            case OAK_LEAVES -> Items.OAK_LEAVES.getDefaultInstance();
            case COAL_ORE -> Items.COAL_ORE.getDefaultInstance();
            case IRON_ORE -> Items.IRON_ORE.getDefaultInstance();
            case COPPER_ORE -> Items.COPPER_ORE.getDefaultInstance();
            case GOLD_ORE -> Items.GOLD_ORE.getDefaultInstance();
            case REDSTONE_ORE -> Items.REDSTONE_ORE.getDefaultInstance();
            case LAPIS_ORE -> Items.LAPIS_ORE.getDefaultInstance();
            case DIAMOND_ORE -> Items.DIAMOND_ORE.getDefaultInstance();
            case EMERALD_ORE -> Items.EMERALD_ORE.getDefaultInstance();
            case NETHERRACK -> Items.NETHERRACK.getDefaultInstance();
            case QUARTZ_ORE -> Items.NETHER_QUARTZ_ORE.getDefaultInstance();
            case END_STONE -> Items.END_STONE.getDefaultInstance();
            case XP -> Items.EXPERIENCE_BOTTLE.getDefaultInstance();
            case SHOVEL -> Items.DIAMOND_SHOVEL.getDefaultInstance();
            case SPEAR -> Items.NETHERITE_SPEAR.getDefaultInstance();
            case TRIDENT -> Items.TRIDENT.getDefaultInstance();
            case HUD -> Items.BUNDLE.getDefaultInstance();
            case INVENTORY -> Items.BUNDLE.getDefaultInstance();
            case HEARTS -> Items.GLISTERING_MELON_SLICE.getDefaultInstance();
            case HUNGER -> Items.COOKED_CHICKEN.getDefaultInstance();
            case XP_BAR -> Items.EXPERIENCE_BOTTLE.getDefaultInstance();
            case CROSSHAIR -> Items.TARGET.getDefaultInstance();
            case FONT -> Items.NAME_TAG.getDefaultInstance();
            case SKY -> Items.CLOCK.getDefaultInstance();
            case SOUND_PEARL -> Items.ENDER_PEARL.getDefaultInstance();
            case SOUND_XP -> Items.EXPERIENCE_BOTTLE.getDefaultInstance();
            case SOUND_BOW -> Items.BOW.getDefaultInstance();
            case SOUND_SHIELD -> Items.SHIELD.getDefaultInstance();
            case SOUND_ANCHOR -> Items.RESPAWN_ANCHOR.getDefaultInstance();
            case SOUND_ARMOR -> Items.DIAMOND_CHESTPLATE.getDefaultInstance();
            case SOUND_HURT -> Items.REDSTONE.getDefaultInstance();
            case SOUND_MACE -> Items.MACE.getDefaultInstance();
            case SOUND_CRYSTAL -> Items.END_CRYSTAL.getDefaultInstance();
            case SOUND_SWORD -> Items.DIAMOND_SWORD.getDefaultInstance();
            case SOUND_EAT -> Items.ENCHANTED_GOLDEN_APPLE.getDefaultInstance();
            case SOUND_TOTEM -> Items.TOTEM_OF_UNDYING.getDefaultInstance();
        };
    }
}
