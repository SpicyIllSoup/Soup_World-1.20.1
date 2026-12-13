package net.spicyillsoup.soupworld.data;

import com.teamabnormals.blueprint.core.data.client.BlueprintBlockStateProvider;
import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RedstoneLampBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraftforge.client.model.generators.BlockModelBuilder;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;
import net.spicyillsoup.soupworld.block.SWblocks;

import java.util.List;

/**
 * Genera blockstates + modelos de bloque (y el modelo de item de cada bloque).
 * Extiende la clase base de Blueprint, igual que el resto de mods de Team Abnormals.
 */
public class SWBlockStateProvider extends BlueprintBlockStateProvider {

    public SWBlockStateProvider(PackOutput output, String modId, ExistingFileHelper helper) {
        super(output, modId, helper);
    }

    @Override
    protected void registerStatesAndModels() {
        // 1) Cubos simples (cube_all): blockstate + modelo + modelo de item
        for (RegistryObject<Block> block : List.of(
                SWblocks.BLACK_ASH_BLOCK,
                SWblocks.ASHEN_NETHER_BRICKS,
                SWblocks.CHISELED_ASHEN_NETHER_BRICKS,
                SWblocks.CRACKED_ASHEN_NETHER_BRICKS,
                SWblocks.CHISELED_CRIMSON_NETHER_BRICKS,
                SWblocks.CRACKED_CRIMSON_NETHER_BRICKS,
                SWblocks.WARPED_NETHER_BRICKS,
                SWblocks.CHISELED_WARPED_NETHER_BRICKS,
                SWblocks.CRACKED_WARPED_NETHER_BRICKS,
                SWblocks.BOOMSTONE,
                SWblocks.POLISHED_NETHERRACK,
                SWblocks.CHISELED_POLISHED_NETHERRACK,
                SWblocks.POLISHED_GLOWSTONE,
                SWblocks.CHISELED_POLISHED_GLOWSTONE,
                SWblocks.UMBRAL_WART_BLOCK,
                SWblocks.TWISTED_SHROOMLIGHT,
                SWblocks.HOLLOW_TWISTED_SHROOMLIGHT,
                SWblocks.HOLLOW_SHROOMLIGHT,
                SWblocks.RAW_IGNITE,
                SWblocks.IGNITE_BLOCK,
                SWblocks.IGNITE_TILES,
                SWblocks.GLOWING_OBSIDIAN,
                SWblocks.CHARRED_PLANKS)) {
            simpleBlockWithItem(block.get(), cubeAll(block.get()));
        }

        // 2) Pilar de ignitio: columna fija (lado + tapa)
        simpleBlockWithItem(SWblocks.IGNITE_PILLAR.get(),
                models().cubeColumn("ignite_pillar", modLoc("block/ignite_pillar"), modLoc("block/ignite_pillar_top")));

        // 3) Nilio umbral: base de netherrack, lado y tapa propios
        simpleBlockWithItem(SWblocks.UMBRAL_NYLIUM.get(),
                models().cubeBottomTop("umbral_nylium",
                        modLoc("block/umbral_nylium_side"),
                        mcLoc("block/netherrack"),
                        modLoc("block/umbral_nylium")));

        // 4) Bloque de hueso de wither: rotado según el eje
        RotatedPillarBlock bone = (RotatedPillarBlock) SWblocks.WITHER_BONE_BLOCK.get();
        axisBlock(bone, modLoc("block/wither_bone_block_side"), modLoc("block/wither_bone_block_top"));
        simpleBlockItem(bone, unchecked(modLoc("block/wither_bone_block")));

        // 5) Lámparas (apagada / encendida)
        lamp(SWblocks.SHROOMLAMP, "shroomlamp");
        lamp(SWblocks.TWISTED_SHROOMLAMP, "twisted_shroomlamp");

        // 6) Caminos de nilio
        nyliumPath(SWblocks.CRIMSON_NYLIUM_PATH, "crimson_nylium_path");
        nyliumPath(SWblocks.WARPED_NYLIUM_PATH, "warped_nylium_path");

        // 7) Thatch (plantilla de Blueprint, con transparencia)
        thatch(SWblocks.CRIMSON_ROOT_THATCH, "crimson_root_thatch");
        thatch(SWblocks.WARPED_ROOT_THATCH, "warped_root_thatch");

        // 8) World chest: el bloque solo aporta la textura de partículas;
        //    la caja se dibuja con el renderizador, y su modelo de item está en SWItemModelProvider.
        simpleBlock(SWblocks.WORLD_CHEST.get(),
                models().getBuilder("world_chest")
                        .parent(unchecked(mcLoc("block/block")))
                        .texture("particle", mcLoc("block/obsidian")));
    }

    private void lamp(RegistryObject<Block> block, String name) {
        ModelFile off = models().cubeAll(name, modLoc("block/" + name));
        ModelFile on = models().cubeAll(name + "_on", modLoc("block/" + name + "_on"));

        getVariantBuilder(block.get())
                .partialState().with(RedstoneLampBlock.LIT, false).modelForState().modelFile(off).addModel()
                .partialState().with(RedstoneLampBlock.LIT, true).modelForState().modelFile(on).addModel();
        simpleBlockItem(block.get(), off);
    }

    /** Camino: bloque de 15/16 de alto con tapa, lado y base propias. */
    private void nyliumPath(RegistryObject<Block> block, String name) {
        BlockModelBuilder model = models().getBuilder(name)
                .parent(unchecked(mcLoc("block/block")))
                .texture("particle", mcLoc("block/netherrack"))
                .texture("top", modLoc("block/" + name + "_top"))
                .texture("side", modLoc("block/" + name + "_side"))
                .texture("bottom", mcLoc("block/netherrack"));

        var element = model.element().from(0, 0, 0).to(16, 15, 16);
        element.face(Direction.DOWN).uvs(0, 0, 16, 16).texture("#bottom").cullface(Direction.DOWN).end();
        element.face(Direction.UP).uvs(0, 0, 16, 16).texture("#top").end();
        for (Direction side : new Direction[]{Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST}) {
            element.face(side).uvs(0, 1, 16, 16).texture("#side").cullface(side).end();
        }
        element.end();

        simpleBlockWithItem(block.get(), model);
    }

    private void thatch(RegistryObject<Block> block, String name) {
        BlockModelBuilder model = models().getBuilder(name)
                .parent(unchecked(new ResourceLocation("blueprint", "block/template_thatch")))
                .texture("thatch", modLoc("block/" + name))
                .texture("extrudes", modLoc("block/" + name + "_extrudes"));
        model.renderType("minecraft:cutout_mipped");

        simpleBlockWithItem(block.get(), model);
    }

    private static ModelFile unchecked(ResourceLocation location) {
        return new ModelFile.UncheckedModelFile(location);
    }
}
