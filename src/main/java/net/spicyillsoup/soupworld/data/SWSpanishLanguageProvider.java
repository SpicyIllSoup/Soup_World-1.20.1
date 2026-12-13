package net.spicyillsoup.soupworld.data;

import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;
import net.spicyillsoup.soupworld.block.SWblocks;
import net.spicyillsoup.soupworld.item.SWItems;

/** Español de México (es_mx). */
public class SWSpanishLanguageProvider extends LanguageProvider {

    public SWSpanishLanguageProvider(PackOutput output, String modId) {
        super(output, modId, "es_mx");
    }

    @Override
    protected void addTranslations() {
        addBlock(SWblocks.BLACK_ASH_BLOCK, "Bloque de ceniza negra");
        addBlock(SWblocks.ASHEN_NETHER_BRICKS, "Ladrillos del Nether negros");
        addBlock(SWblocks.CHISELED_ASHEN_NETHER_BRICKS, "Ladrillos del Nether negros grabados");
        addBlock(SWblocks.CRACKED_ASHEN_NETHER_BRICKS, "Ladrillos del Nether negros rotos");
        addBlock(SWblocks.CHISELED_CRIMSON_NETHER_BRICKS, "Ladrillos del Nether rojos grabados");
        addBlock(SWblocks.CRACKED_CRIMSON_NETHER_BRICKS, "Ladrillos del Nether rojos rotos");
        addBlock(SWblocks.WARPED_NETHER_BRICKS, "Ladrillos del Nether azules");
        addBlock(SWblocks.CHISELED_WARPED_NETHER_BRICKS, "Ladrillos del Nether azules grabados");
        addBlock(SWblocks.CRACKED_WARPED_NETHER_BRICKS, "Ladrillos del Nether azules rotos");
        addBlock(SWblocks.BOOMSTONE, "Piedra explosiva");
        addBlock(SWblocks.POLISHED_NETHERRACK, "Netherrack pulida");
        addBlock(SWblocks.CHISELED_POLISHED_NETHERRACK, "Netherrack pulida grabada");
        addBlock(SWblocks.POLISHED_GLOWSTONE, "Piedra luminosa pulida");
        addBlock(SWblocks.CHISELED_POLISHED_GLOWSTONE, "Piedra luminosa pulida grabada");
        addBlock(SWblocks.UMBRAL_WART_BLOCK, "Bloque de verrugas de umbral");
        addBlock(SWblocks.UMBRAL_NYLIUM, "Nilio umbral");
        addBlock(SWblocks.TWISTED_SHROOMLIGHT, "Hongo luminoso distorsionado");
        addBlock(SWblocks.HOLLOW_TWISTED_SHROOMLIGHT, "Hongo luminoso distorsionado hueco");
        addBlock(SWblocks.HOLLOW_SHROOMLIGHT, "Hongo luminoso hueco");
        addBlock(SWblocks.SHROOMLAMP, "Lámpongo");
        addBlock(SWblocks.TWISTED_SHROOMLAMP, "Lámpongo distorsionado");
        addBlock(SWblocks.RAW_IGNITE, "Ignitio en bruto");
        addBlock(SWblocks.IGNITE_BLOCK, "Bloque de ignitio");
        addBlock(SWblocks.IGNITE_PILLAR, "Pilar de ignitio");
        addBlock(SWblocks.IGNITE_TILES, "Azulejos de ignitio");
        addBlock(SWblocks.GLOWING_OBSIDIAN, "Obsidiana brillante");
        addBlock(SWblocks.CHARRED_PLANKS, "Tablones chamuscados");
        addBlock(SWblocks.WITHER_BONE_BLOCK, "Bloque de huesos de wither");
        addBlock(SWblocks.CRIMSON_NYLIUM_PATH, "Camino de nilio carmesí");
        addBlock(SWblocks.WARPED_NYLIUM_PATH, "Camino de nilio distorsionado");
        addBlock(SWblocks.WORLD_CHEST, "Cofre mundial");
        addBlock(SWblocks.CRIMSON_ROOT_THATCH, "Paja de raíces carmesí");
        addBlock(SWblocks.WARPED_ROOT_THATCH, "Paja de raíces distorsionadas");

        addItem(SWItems.BLACK_ASH, "Ceniza negra");
        addItem(SWItems.IGNITE_INGOT, "Lingote de ignitio");
        addItem(SWItems.IGNITE_NUGGET, "Pepita de ignitio");
        addItem(SWItems.STRIDER_BUCKET, "Cubeta con strider");
        addItem(SWItems.RIBS, "Costillas");
        addItem(SWItems.COOKED_RIBS, "Costillas cocinadas");
        addItem(SWItems.SHROOMFRUIT, "Frutongo");
        addItem(SWItems.TWISTED_SHROOMFRUIT, "Frutongo distorsionado");
        addItem(SWItems.GALLOPEDE_SHELL, "Caparazón de gallopede");
        addItem(SWItems.HOGLIN_TUSK, "Colmillo de hoglin");
        addItem(SWItems.WARPED_WART, "Verruga distorsionada");
        addItem(SWItems.WARPED_SPORES, "Esporas distorsionadas");
        addItem(SWItems.WITHER_BONE, "Hueso de wither");
        addItem(SWItems.WITHER_BONE_MEAL, "Hueso molido de wither");
        addItem(SWItems.ASHEN_ARROW, "Flecha en cenizas");

        add("container.soupworld.world_chest", "Cofre mundial");
        add("creativetab.mod_tab", "Soup's World");
    }
}
