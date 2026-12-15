package net.spicyillsoup.soupworld.data;

import com.teamabnormals.blueprint.core.data.client.BlueprintBlockStateProvider;
import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.Half;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.level.block.state.properties.StairsShape;
import net.minecraftforge.client.model.generators.BlockModelBuilder;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;
import net.spicyillsoup.soupworld.block.SWblocks;

import java.util.List;

public class SWBlockStateProvider extends BlueprintBlockStateProvider {

    public SWBlockStateProvider(PackOutput output, String modId, ExistingFileHelper helper) {
        super(output, modId, helper);
    }

    @Override
    protected void registerStatesAndModels() {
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
                SWblocks.CHISELED_IGNITE_TILES,
                SWblocks.HEATED_RAW_IGNITE,
                SWblocks.HEATED_IGNITE_BLOCK,
                SWblocks.HEATED_IGNITE_TILES,
                SWblocks.HEATED_CHISELED_IGNITE_TILES,
                SWblocks.GLOWING_OBSIDIAN,
                SWblocks.CHARRED_PLANKS)) {
            simpleBlockWithItem(block.get(), cubeAll(block.get()));
        }

        bars(SWblocks.IGNITE_BARS);
        bars(SWblocks.HEATED_IGNITE_BARS);

        stairs(SWblocks.ASHEN_NETHER_BRICKS_STAIRS, blockTexture(SWblocks.ASHEN_NETHER_BRICKS.get()));
        slab(SWblocks.ASHEN_NETHER_BRICKS_SLAB, SWblocks.ASHEN_NETHER_BRICKS, blockTexture(SWblocks.ASHEN_NETHER_BRICKS.get()));
        wall(SWblocks.ASHEN_NETHER_BRICKS_WALL, blockTexture(SWblocks.ASHEN_NETHER_BRICKS.get()));
        fenceBlock(((FenceBlock) SWblocks.ASHEN_NETHER_BRICKS_FENCE.get()), blockTexture(SWblocks.ASHEN_NETHER_BRICKS.get()));

        fence(SWblocks.CRIMSON_NETHER_BRICKS_FENCE, blockTexture(Blocks.RED_NETHER_BRICKS));

        stairs(SWblocks.WARPED_NETHER_BRICKS_STAIRS, blockTexture(SWblocks.WARPED_NETHER_BRICKS.get()));
        slab(SWblocks.WARPED_NETHER_BRICKS_SLAB, SWblocks.WARPED_NETHER_BRICKS, blockTexture(SWblocks.WARPED_NETHER_BRICKS.get()));
        wall(SWblocks.WARPED_NETHER_BRICKS_WALL, blockTexture(SWblocks.WARPED_NETHER_BRICKS.get()));
        fenceBlock(((FenceBlock) SWblocks.WARPED_NETHER_BRICKS_FENCE.get()), blockTexture(SWblocks.WARPED_NETHER_BRICKS.get()));

        stairs(SWblocks.POLISHED_NETHERRACK_STAIRS, blockTexture(SWblocks.POLISHED_NETHERRACK.get()));
        slab(SWblocks.POLISHED_NETHERRACK_SLAB, SWblocks.POLISHED_NETHERRACK, blockTexture(SWblocks.POLISHED_NETHERRACK.get()));
        wall(SWblocks.POLISHED_NETHERRACK_WALL, blockTexture(SWblocks.POLISHED_NETHERRACK.get()));

        stairs(SWblocks.CHARRED_STAIRS, blockTexture(SWblocks.CHARRED_PLANKS.get()));
        slab(SWblocks.CHARRED_SLAB, SWblocks.CHARRED_PLANKS, blockTexture(SWblocks.CHARRED_PLANKS.get()));
        fenceBlock(((FenceBlock) SWblocks.CHARRED_FENCE.get()), blockTexture(SWblocks.CHARRED_PLANKS.get()));
        fenceGate(SWblocks.CHARRED_FENCE_GATE, blockTexture(SWblocks.CHARRED_PLANKS.get()));
        buttonBlock(((ButtonBlock) SWblocks.CHARRED_BUTTON.get()), blockTexture(SWblocks.CHARRED_PLANKS.get()));
        pressurePlate(SWblocks.CHARRED_PRESSURE_PLATE, blockTexture(SWblocks.CHARRED_PLANKS.get()));

        fumarole(SWblocks.NETHERRACK_FUMAROLE,
                mcLoc("block/netherrack"),
                mcLoc("block/netherrack"),
                modLoc("block/netherrack_fumarole"));
        fumarole(SWblocks.BLACKSTONE_FUMAROLE,
                mcLoc("block/blackstone"),
                mcLoc("block/blackstone"),
                modLoc("block/blackstone_fumarole"));
        fumarole(SWblocks.BASALT_FUMAROLE,
                mcLoc("block/basalt_side"),
                mcLoc("block/basalt_top"),
                modLoc("block/basalt_fumarole"));

        simpleBlockWithItem(SWblocks.IGNITE_PILLAR.get(),
                models().cubeColumn("ignite_pillar", modLoc("block/ignite_pillar"), modLoc("block/ignite_pillar_top")));
        simpleBlockWithItem(SWblocks.HEATED_IGNITE_PILLAR.get(),
                models().cubeColumn("heated_ignite_pillar", modLoc("block/heated_ignite_pillar"), modLoc("block/heated_ignite_pillar_top")));

        simpleBlockWithItem(SWblocks.UMBRAL_NYLIUM.get(),
                models().cubeBottomTop("umbral_nylium",
                        modLoc("block/umbral_nylium_side"),
                        mcLoc("block/netherrack"),
                        modLoc("block/umbral_nylium")));

        RotatedPillarBlock bone = (RotatedPillarBlock) SWblocks.WITHER_BONE_BLOCK.get();
        axisBlock(bone, modLoc("block/wither_bone_block_side"), modLoc("block/wither_bone_block_top"));
        simpleBlockItem(bone, unchecked(modLoc("block/wither_bone_block")));

        lamp(SWblocks.SHROOMLAMP, "shroomlamp");
        lamp(SWblocks.TWISTED_SHROOMLAMP, "twisted_shroomlamp");

        nyliumPath(SWblocks.CRIMSON_NYLIUM_PATH, "crimson_nylium_path");
        nyliumPath(SWblocks.WARPED_NYLIUM_PATH, "warped_nylium_path");

        thatch(SWblocks.CRIMSON_ROOT_THATCH, SWblocks.CRIMSON_ROOT_THATCH_STAIRS,
                SWblocks.CRIMSON_ROOT_THATCH_SLAB, "crimson_root_thatch");
        thatch(SWblocks.WARPED_ROOT_THATCH, SWblocks.WARPED_ROOT_THATCH_STAIRS,
                SWblocks.WARPED_ROOT_THATCH_SLAB, "warped_root_thatch");

        simpleBlock(SWblocks.WORLD_CHEST.get(),
                models().getBuilder("world_chest")
                        .parent(unchecked(mcLoc("block/block")))
                        .texture("particle", mcLoc("block/obsidian")));
    }
    private void stairs(RegistryObject<Block> block, ResourceLocation texture) {
        stairsBlock((StairBlock) block.get(), texture);
        simpleBlockItem(block.get(), unchecked(modLoc("block/" + block.getId().getPath())));
    }

    private void slab(RegistryObject<Block> slab, RegistryObject<Block> fullBlock, ResourceLocation texture) {
        slabBlock((SlabBlock) slab.get(), modLoc("block/" + fullBlock.getId().getPath()), texture);
        simpleBlockItem(slab.get(), unchecked(modLoc("block/" + slab.getId().getPath())));
    }
    private void fumarole(
            RegistryObject<Block> slab,
            ResourceLocation bottomTexture,
            ResourceLocation topTexture,
            ResourceLocation sideTexture) {

        ModelFile model = models().slab(
                slab.getId().getPath(),
                bottomTexture,
                topTexture,
                sideTexture);

        getVariantBuilder(slab.get())
                .forAllStates(state -> ConfiguredModel.builder().modelFile(model).build());

        simpleBlockItem(slab.get(), unchecked(modLoc("block/" + slab.getId().getPath())));
    }

    private void wall(RegistryObject<Block> block, ResourceLocation texture) {
        wallBlock((WallBlock) block.get(), texture);
        simpleBlockItem(block.get(), models().wallInventory(block.getId().getPath() + "_inventory", texture));
    }

    private void fence(RegistryObject<Block> block, ResourceLocation texture) {
        fenceBlock((FenceBlock) block.get(), texture);
        simpleBlockItem(block.get(), models().fenceInventory(block.getId().getPath() + "_inventory", texture));
    }

    private void fenceGate(RegistryObject<Block> block, ResourceLocation texture) {
        fenceGateBlock((FenceGateBlock) block.get(), texture);
        simpleBlockItem(block.get(), unchecked(modLoc("block/" + block.getId().getPath())));
    }

    private void pressurePlate(RegistryObject<Block> block, ResourceLocation texture) {
        pressurePlateBlock((PressurePlateBlock) block.get(), texture);
        simpleBlockItem(block.get(), unchecked(modLoc("block/" + block.getId().getPath())));
    }

    private void lamp(RegistryObject<Block> block, String name) {
        ModelFile off = models().cubeAll(name, modLoc("block/" + name));
        ModelFile on = models().cubeAll(name + "_on", modLoc("block/" + name + "_on"));

        getVariantBuilder(block.get())
                .partialState().with(RedstoneLampBlock.LIT, false).modelForState().modelFile(off).addModel()
                .partialState().with(RedstoneLampBlock.LIT, true).modelForState().modelFile(on).addModel();
        simpleBlockItem(block.get(), off);
    }

    private void bars(RegistryObject<Block> block) {
        String name = block.getId().getPath();
        ResourceLocation pane = modLoc("block/" + name);
        ResourceLocation edge = modLoc("block/" + name + "_edge");
        paneBlockWithRenderType((IronBarsBlock) block.get(), pane, edge, "cutout_mipped");
        itemModels().withExistingParent(name, mcLoc("item/generated")).texture("layer0", pane);
    }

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

    private void thatch(RegistryObject<Block> block, RegistryObject<Block> stairs,
                        RegistryObject<Block> slab, String name) {
        ModelFile full = thatchModel(name, "template_thatch", name);
        simpleBlockWithItem(block.get(), full);

        thatchStairs((StairBlock) stairs.get(), name);

        ModelFile bottom = thatchModel(name + "_slab", "template_thatch_slab", name);
        ModelFile top = thatchModel(name + "_slab_top", "template_thatch_slab_top", name);
        slabBlock((SlabBlock) slab.get(), bottom, top, full);
        simpleBlockItem(slab.get(), bottom);
    }

    private static final int STRAIGHT_TOP_YAW = 180;
    private static final int CORNER_TOP_YAW = 0;

    private void thatchStairs(StairBlock block, String name) {
        ModelFile straight    = thatchModel(name + "_stairs",           "template_thatch_stairs",           name);
        ModelFile inner       = thatchModel(name + "_stairs_inner",     "template_thatch_stairs_inner",     name);
        ModelFile outer       = thatchModel(name + "_stairs_outer",     "template_thatch_stairs_outer",     name);
        ModelFile straightTop = thatchModel(name + "_stairs_top",       "template_thatch_stairs_top",       name);
        ModelFile innerTop    = thatchModel(name + "_stairs_inner_top", "template_thatch_stairs_inner_top", name);
        ModelFile outerTop    = thatchModel(name + "_stairs_outer_top", "template_thatch_stairs_outer_top", name);

        getVariantBuilder(block).forAllStatesExcept(state -> {
            Direction facing = state.getValue(StairBlock.FACING);
            boolean top = state.getValue(StairBlock.HALF) == Half.TOP;
            StairsShape shape = state.getValue(StairBlock.SHAPE);

            int yRot = (int) facing.getClockWise().toYRot();
            if (shape == StairsShape.INNER_LEFT || shape == StairsShape.OUTER_LEFT) yRot += 270;
            if (top) yRot += (shape == StairsShape.STRAIGHT ? STRAIGHT_TOP_YAW : CORNER_TOP_YAW);
            yRot %= 360;

            ModelFile model = switch (shape) {
                case STRAIGHT -> top ? straightTop : straight;
                case INNER_LEFT, INNER_RIGHT -> top ? innerTop : inner;
                default -> top ? outerTop : outer;
            };

            return ConfiguredModel.builder()
                    .modelFile(model)
                    .rotationY(yRot)
                    .uvLock(yRot != 0)
                    .build();
        }, StairBlock.WATERLOGGED);

        simpleBlockItem(block, straight);
    }

    private BlockModelBuilder thatchModel(String modelName, String template, String textureName) {
        BlockModelBuilder model = models().getBuilder(modelName)
                .parent(unchecked(new ResourceLocation("blueprint", "block/" + template)))
                .texture("thatch", modLoc("block/" + textureName))
                .texture("extrudes", modLoc("block/" + textureName + "_extrudes"));
        model.renderType("minecraft:cutout_mipped");
        return model;
    }

    private static ModelFile unchecked(ResourceLocation location) {
        return new ModelFile.UncheckedModelFile(location);
    }
}
