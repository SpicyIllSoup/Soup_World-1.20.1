package net.spicyillsoup.soupworld.data;

import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;
import net.spicyillsoup.soupworld.block.SWblocks;
import net.spicyillsoup.soupworld.item.SWItems;

public class SWLanguageProvider extends LanguageProvider {

    public SWLanguageProvider(PackOutput output, String modId) {
        super(output, modId, "en_us");
    }

    @Override
    protected void addTranslations() {
        addBlock(SWblocks.BLACK_ASH_BLOCK, "Black Ash Block");
        addBlock(SWblocks.ASHEN_NETHER_BRICKS, "Ashen Nether Bricks");
        addBlock(SWblocks.ASHEN_NETHER_BRICKS_STAIRS, "Ashen Nether Bricks Stairs");
        addBlock(SWblocks.ASHEN_NETHER_BRICKS_SLAB, "Ashen Nether Bricks Slab");
        addBlock(SWblocks.ASHEN_NETHER_BRICKS_WALL, "Ashen Nether Bricks Wall");
        addBlock(SWblocks.ASHEN_NETHER_BRICKS_FENCE, "Ashen Nether Bricks Fence");
        addBlock(SWblocks.CHISELED_ASHEN_NETHER_BRICKS, "Chiseled Ashen Nether Bricks");
        addBlock(SWblocks.CRACKED_ASHEN_NETHER_BRICKS, "Cracked Ashen Nether Bricks");
        addBlock(SWblocks.CRIMSON_NETHER_BRICKS_FENCE, "Crimson Nether Bricks Fence");
        addBlock(SWblocks.CHISELED_CRIMSON_NETHER_BRICKS, "Chiseled Crimson Nether Bricks");
        addBlock(SWblocks.CRACKED_CRIMSON_NETHER_BRICKS, "Cracked Crimson Nether Bricks");
        addBlock(SWblocks.WARPED_NETHER_BRICKS, "Warped Nether Bricks");
        addBlock(SWblocks.WARPED_NETHER_BRICKS_FENCE, "Warped Nether Bricks Fence");
        addBlock(SWblocks.WARPED_NETHER_BRICKS_SLAB, "Warped Nether Bricks Slab");
        addBlock(SWblocks.WARPED_NETHER_BRICKS_STAIRS, "Warped Nether Bricks Stairs");
        addBlock(SWblocks.WARPED_NETHER_BRICKS_WALL, "Warped Nether Bricks Wall");
        addBlock(SWblocks.CHISELED_WARPED_NETHER_BRICKS, "Chiseled Warped Nether Bricks");
        addBlock(SWblocks.CRACKED_WARPED_NETHER_BRICKS, "Cracked Warped Nether Bricks");
        addBlock(SWblocks.BOOMSTONE, "Boomstone");
        addBlock(SWblocks.POLISHED_NETHERRACK, "Polished Netherrack");
        addBlock(SWblocks.POLISHED_NETHERRACK_STAIRS, "Polished Netherrack Stairs");
        addBlock(SWblocks.POLISHED_NETHERRACK_SLAB, "Polished Netherrack Slab");
        addBlock(SWblocks.POLISHED_NETHERRACK_WALL, "Polished Netherrack Wall");
        addBlock(SWblocks.CHISELED_POLISHED_NETHERRACK, "Chiseled Polished Netherrack");
        addBlock(SWblocks.POLISHED_GLOWSTONE, "Polished Glowstone");
        addBlock(SWblocks.CHISELED_POLISHED_GLOWSTONE, "Chiseled Polished Glowstone");
        addBlock(SWblocks.UMBRAL_WART_BLOCK, "Umbral Wart Block");
        addBlock(SWblocks.UMBRAL_NYLIUM, "Umbral Nylium");
        addBlock(SWblocks.TWISTED_SHROOMLIGHT, "Twisted Shroomlight");
        addBlock(SWblocks.HOLLOW_TWISTED_SHROOMLIGHT, "Twisted Hollow Shroomlight");
        addBlock(SWblocks.HOLLOW_SHROOMLIGHT, "Hollow Shroomlight");
        addBlock(SWblocks.SHROOMLAMP, "Shroomlamp");
        addBlock(SWblocks.TWISTED_SHROOMLAMP, "Twisted Shroomlamp");
        addBlock(SWblocks.RAW_IGNITE, "Raw Ignite");
        addBlock(SWblocks.IGNITE_BLOCK, "Ignite Block");
        addBlock(SWblocks.IGNITE_PILLAR, "Ignite Pillar");
        addBlock(SWblocks.IGNITE_TILES, "Ignite Tiles");
        addBlock(SWblocks.IGNITE_BARS, "Ignite Bars");
        addBlock(SWblocks.CHISELED_IGNITE_TILES, "Chiseled Ignite Tiles");
        addBlock(SWblocks.HEATED_RAW_IGNITE, "Heated Raw Ignite");
        addBlock(SWblocks.HEATED_IGNITE_BLOCK, "Heated Ignite Block");
        addBlock(SWblocks.HEATED_IGNITE_PILLAR, "Heated Ignite Pillar");
        addBlock(SWblocks.HEATED_IGNITE_TILES, "Heated Ignite Tiles");
        addBlock(SWblocks.HEATED_IGNITE_BARS, "Heated Ignite Bars");
        addBlock(SWblocks.HEATED_CHISELED_IGNITE_TILES, "Heated Chiseled Ignite Tiles");
        addBlock(SWblocks.GLOWING_OBSIDIAN, "Glowing Obsidian");
        addBlock(SWblocks.CHARRED_PLANKS, "Charred Planks");
        addBlock(SWblocks.CHARRED_STAIRS, "Charred Stairs");
        addBlock(SWblocks.CHARRED_SLAB, "Charred Slab");
        addBlock(SWblocks.CHARRED_FENCE, "Charred Fence");
        addBlock(SWblocks.CHARRED_FENCE_GATE, "Charred Fence Gate");
        addBlock(SWblocks.CHARRED_BUTTON, "Charred Button");
        addBlock(SWblocks.CHARRED_PRESSURE_PLATE, "Charred Pressure Plate");
        addBlock(SWblocks.WITHER_BONE_BLOCK, "Wither Bone Block");
        addBlock(SWblocks.CRIMSON_NYLIUM_PATH, "Crimson Nylium Path");
        addBlock(SWblocks.WARPED_NYLIUM_PATH, "Warped Nylium Path");
        addBlock(SWblocks.WORLD_CHEST, "World Chest");
        addBlock(SWblocks.CRIMSON_ROOT_THATCH, "Crimson Root Thatch");
        addBlock(SWblocks.CRIMSON_ROOT_THATCH_STAIRS, "Crimson Root Thatch Stairs");
        addBlock(SWblocks.CRIMSON_ROOT_THATCH_SLAB, "Crimson Root Thatch Slab");
        addBlock(SWblocks.WARPED_ROOT_THATCH, "Warped Root Thatch");
        addBlock(SWblocks.WARPED_ROOT_THATCH_STAIRS, "Warped Root Thatch Stairs");
        addBlock(SWblocks.WARPED_ROOT_THATCH_SLAB, "Warped Root Thatch Slab");
        addBlock(SWblocks.BASALT_FUMAROLE, "Basalt Fumarole");
        addBlock(SWblocks.BLACKSTONE_FUMAROLE, "Blackstone Fumarole");
        addBlock(SWblocks.NETHERRACK_FUMAROLE, "Netherrack Fumarole");

        addItem(SWItems.BLACK_ASH, "Black Ash");
        addItem(SWItems.IGNITE_INGOT, "Ignite Ingot");
        addItem(SWItems.IGNITE_NUGGET, "Ignite Nugget");
        addItem(SWItems.STRIDER_BUCKET, "Strider Bucket");
        addItem(SWItems.RIBS, "Ribs");
        addItem(SWItems.COOKED_RIBS, "Cooked Ribs");
        addItem(SWItems.SHROOMFRUIT, "Shroomfruit");
        addItem(SWItems.SHROOMJUICE, "Shroomjuice");
        addItem(SWItems.TWISTED_SHROOMFRUIT, "Twisted Shroomfruit");
        addItem(SWItems.TWISTED_SHROOMJUICE, "Twisted Shroomjuice");
        addItem(SWItems.GALLOPEDE_SHELL, "Gallopede Shell");
        addItem(SWItems.GALLOPEDE_SHELL_HELMET, "Gallopede Shell Helmet");
        addItem(SWItems.HOGLIN_TUSK, "Hoglin Tusk");
        addItem(SWItems.WARPED_WART, "Warped Wart");
        addItem(SWItems.WARPED_SPORES, "Warped Spores");
        addItem(SWItems.WITHER_BONE, "Wither Bone");
        addItem(SWItems.WITHER_BONE_MEAL, "Wither Bone Meal");
        addItem(SWItems.ASHEN_ARROW, "Ashen Arrow");

        add("effect.soupworld.infested", "Infested");
        add("item.minecraft.potion.effect.infested", "Potion of Infested");
        add("item.minecraft.splash_potion.effect.infested", "Splash Potion of Infested");
        add("item.minecraft.lingering_potion.effect.infested", "Lingering Potion of Infested");
        add("item.minecraft.tipped_arrow.effect.infested", "Arrow of Infested");

        add("container.soupworld.world_chest", "World Chest");

        add("creativetab.mod_tab", "Soup's World");
    }
}
