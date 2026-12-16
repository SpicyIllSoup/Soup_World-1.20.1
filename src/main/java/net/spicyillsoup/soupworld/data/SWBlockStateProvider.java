package net.spicyillsoup.soupworld.data;

import com.teamabnormals.blueprint.core.data.client.BlueprintBlockStateProvider;
import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.Half;
import net.minecraft.world.level.block.state.properties.StairsShape;
import net.minecraftforge.client.model.generators.BlockModelBuilder;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;
import net.spicyillsoup.soupworld.block.SWBlocks;
import net.spicyillsoup.soupworld.block.custom.HangingWartBlock;

import java.util.List;

public class SWBlockStateProvider extends BlueprintBlockStateProvider {

    public SWBlockStateProvider(PackOutput output, String modId, ExistingFileHelper helper) {
        super(output, modId, helper);
    }

    @Override
    protected void registerStatesAndModels() {
        for (RegistryObject<Block> block : List.of(
                SWBlocks.BLACK_ASH_BLOCK,
                SWBlocks.ASHEN_NETHER_BRICKS,
                SWBlocks.CHISELED_ASHEN_NETHER_BRICKS,
                SWBlocks.CRACKED_ASHEN_NETHER_BRICKS,
                SWBlocks.CHISELED_CRIMSON_NETHER_BRICKS,
                SWBlocks.CRACKED_CRIMSON_NETHER_BRICKS,
                SWBlocks.WARPED_NETHER_BRICKS,
                SWBlocks.CHISELED_WARPED_NETHER_BRICKS,
                SWBlocks.CRACKED_WARPED_NETHER_BRICKS,
                SWBlocks.BOOMSTONE,
                SWBlocks.POLISHED_NETHERRACK,
                SWBlocks.CHISELED_POLISHED_NETHERRACK,
                SWBlocks.POLISHED_GLOWSTONE,
                SWBlocks.CHISELED_POLISHED_GLOWSTONE,
                SWBlocks.UMBRAL_WART_BLOCK,
                SWBlocks.TWISTED_SHROOMLIGHT,
                SWBlocks.HOLLOW_TWISTED_SHROOMLIGHT,
                SWBlocks.HOLLOW_SHROOMLIGHT,
                SWBlocks.RAW_IGNITE,
                SWBlocks.IGNITE_BLOCK,
                SWBlocks.IGNITE_TILES,
                SWBlocks.CHISELED_IGNITE_TILES,
                SWBlocks.HEATED_RAW_IGNITE,
                SWBlocks.HEATED_IGNITE_BLOCK,
                SWBlocks.HEATED_IGNITE_TILES,
                SWBlocks.HEATED_CHISELED_IGNITE_TILES,
                SWBlocks.GLOWING_OBSIDIAN,
                SWBlocks.CHARRED_PLANKS)) {
            simpleBlockWithItem(block.get(), cubeAll(block.get()));
        }

        ModelFile signModel = models().sign("charred_sign", blockTexture(SWBlocks.CHARRED_PLANKS.get()));
        signBlock(SWBlocks.CHARRED_SIGN.getFirst().get(), SWBlocks.CHARRED_SIGN.getSecond().get(), signModel);

        bars(SWBlocks.IGNITE_BARS);
        bars(SWBlocks.HEATED_IGNITE_BARS);

        stairs(SWBlocks.ASHEN_NETHER_BRICKS_STAIRS, blockTexture(SWBlocks.ASHEN_NETHER_BRICKS.get()));
        slab(SWBlocks.ASHEN_NETHER_BRICKS_SLAB, SWBlocks.ASHEN_NETHER_BRICKS, blockTexture(SWBlocks.ASHEN_NETHER_BRICKS.get()));
        wall(SWBlocks.ASHEN_NETHER_BRICKS_WALL, blockTexture(SWBlocks.ASHEN_NETHER_BRICKS.get()));
        fenceBlock(((FenceBlock) SWBlocks.ASHEN_NETHER_BRICKS_FENCE.get()), blockTexture(SWBlocks.ASHEN_NETHER_BRICKS.get()));

        fence(SWBlocks.CRIMSON_NETHER_BRICKS_FENCE, blockTexture(Blocks.RED_NETHER_BRICKS));

        stairs(SWBlocks.WARPED_NETHER_BRICKS_STAIRS, blockTexture(SWBlocks.WARPED_NETHER_BRICKS.get()));
        slab(SWBlocks.WARPED_NETHER_BRICKS_SLAB, SWBlocks.WARPED_NETHER_BRICKS, blockTexture(SWBlocks.WARPED_NETHER_BRICKS.get()));
        wall(SWBlocks.WARPED_NETHER_BRICKS_WALL, blockTexture(SWBlocks.WARPED_NETHER_BRICKS.get()));
        fenceBlock(((FenceBlock) SWBlocks.WARPED_NETHER_BRICKS_FENCE.get()), blockTexture(SWBlocks.WARPED_NETHER_BRICKS.get()));

        stairs(SWBlocks.POLISHED_NETHERRACK_STAIRS, blockTexture(SWBlocks.POLISHED_NETHERRACK.get()));
        slab(SWBlocks.POLISHED_NETHERRACK_SLAB, SWBlocks.POLISHED_NETHERRACK, blockTexture(SWBlocks.POLISHED_NETHERRACK.get()));
        wall(SWBlocks.POLISHED_NETHERRACK_WALL, blockTexture(SWBlocks.POLISHED_NETHERRACK.get()));

        stairs(SWBlocks.CHARRED_STAIRS, blockTexture(SWBlocks.CHARRED_PLANKS.get()));
        slab(SWBlocks.CHARRED_SLAB, SWBlocks.CHARRED_PLANKS, blockTexture(SWBlocks.CHARRED_PLANKS.get()));
        fenceBlock(((FenceBlock) SWBlocks.CHARRED_FENCE.get()), blockTexture(SWBlocks.CHARRED_PLANKS.get()));
        fenceGate(SWBlocks.CHARRED_FENCE_GATE, blockTexture(SWBlocks.CHARRED_PLANKS.get()));
        buttonBlock(((ButtonBlock) SWBlocks.CHARRED_BUTTON.get()), blockTexture(SWBlocks.CHARRED_PLANKS.get()));
        pressurePlate(SWBlocks.CHARRED_PRESSURE_PLATE, blockTexture(SWBlocks.CHARRED_PLANKS.get()));

        fumarole(SWBlocks.NETHERRACK_FUMAROLE,
                mcLoc("block/netherrack"),
                mcLoc("block/netherrack"),
                modLoc("block/netherrack_fumarole"));
        fumarole(SWBlocks.BLACKSTONE_FUMAROLE,
                mcLoc("block/blackstone"),
                mcLoc("block/blackstone"),
                modLoc("block/blackstone_fumarole"));
        fumarole(SWBlocks.BASALT_FUMAROLE,
                mcLoc("block/basalt_side"),
                mcLoc("block/basalt_top"),
                modLoc("block/basalt_fumarole"));

        simpleBlockWithItem(SWBlocks.IGNITE_PILLAR.get(),
                models().cubeColumn("ignite_pillar", modLoc("block/ignite_pillar"), modLoc("block/ignite_pillar_top")));
        simpleBlockWithItem(SWBlocks.HEATED_IGNITE_PILLAR.get(),
                models().cubeColumn("heated_ignite_pillar", modLoc("block/heated_ignite_pillar"), modLoc("block/heated_ignite_pillar_top")));

        simpleBlockWithItem(SWBlocks.UMBRAL_NYLIUM.get(),
                models().cubeBottomTop("umbral_nylium",
                        modLoc("block/umbral_nylium_side"),
                        mcLoc("block/netherrack"),
                        modLoc("block/umbral_nylium")));

        RotatedPillarBlock bone = (RotatedPillarBlock) SWBlocks.WITHER_BONE_BLOCK.get();
        axisBlock(bone, modLoc("block/wither_bone_block_side"), modLoc("block/wither_bone_block_top"));
        simpleBlockItem(bone, unchecked(modLoc("block/wither_bone_block")));

        logBlock(((RotatedPillarBlock) SWBlocks.CHARRED_CHERRY_LOG.get()));
        axisBlock((RotatedPillarBlock) SWBlocks.CHARRED_CHERRY_WOOD.get(), blockTexture(SWBlocks.CHARRED_CHERRY_LOG.get()), blockTexture(SWBlocks.CHARRED_CHERRY_LOG.get()));
        logBlock(((RotatedPillarBlock) SWBlocks.CHARRED_STRIPPED_CHERRY_LOG.get()));
        axisBlock((RotatedPillarBlock) SWBlocks.CHARRED_STRIPPED_CHERRY_WOOD.get(), blockTexture(SWBlocks.CHARRED_STRIPPED_CHERRY_LOG.get()), blockTexture(SWBlocks.CHARRED_STRIPPED_CHERRY_LOG.get()));

        lamp(SWBlocks.SHROOMLAMP, "shroomlamp");
        lamp(SWBlocks.TWISTED_SHROOMLAMP, "twisted_shroomlamp");

        nyliumPath(SWBlocks.CRIMSON_NYLIUM_PATH, "crimson_nylium_path");
        nyliumPath(SWBlocks.WARPED_NYLIUM_PATH, "warped_nylium_path");

        thatch(SWBlocks.CRIMSON_ROOT_THATCH, SWBlocks.CRIMSON_ROOT_THATCH_STAIRS,
                SWBlocks.CRIMSON_ROOT_THATCH_SLAB, "crimson_root_thatch");
        thatch(SWBlocks.WARPED_ROOT_THATCH, SWBlocks.WARPED_ROOT_THATCH_STAIRS,
                SWBlocks.WARPED_ROOT_THATCH_SLAB, "warped_root_thatch");

        crate(SWBlocks.SHROOMFRUIT_CRATE, "shroomfruit_crate");
        crate(SWBlocks.TWISTED_SHROOMFRUIT_CRATE, "twisted_shroomfruit_crate");
        crate(SWBlocks.WARPED_WART_SACK, "warped_wart_sack");

        shroomstem(SWBlocks.SHROOMSTEM);
        shroomstem(SWBlocks.TWISTED_SHROOMSTEM);

        simpleBlock(SWBlocks.WORLD_CHEST.get(),
                models().getBuilder("world_chest")
                        .parent(unchecked(mcLoc("block/block")))
                        .texture("particle", mcLoc("block/obsidian")));

        hangingWart(SWBlocks.WARPED_WART);
    }
    private void stairs(RegistryObject<Block> block, ResourceLocation texture) {
        stairsBlock((StairBlock) block.get(), texture);
        simpleBlockItem(block.get(), unchecked(modLoc("block/" + block.getId().getPath())));
    }

    private void slab(RegistryObject<Block> slab, RegistryObject<Block> fullBlock, ResourceLocation texture) {
        slabBlock((SlabBlock) slab.get(), modLoc("block/" + fullBlock.getId().getPath()), texture);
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

    private void crate(RegistryObject<Block> block, String name) {
        BlockModelBuilder model = models().getBuilder(name)
                .parent(unchecked(mcLoc("block/cube_bottom_top")))
                .texture("top", modLoc("block/" + name + "_top"))
                .texture("bottom", modLoc("block/" + name + "_bottom"))
                .texture("side", modLoc("block/" + name + "_side"));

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

    private void fumarole(RegistryObject<Block> slab,
            ResourceLocation bottomTexture,
            ResourceLocation topTexture,
            ResourceLocation sideTexture) {

        ModelFile model = models().slab(slab.getId().getPath(),
                bottomTexture,
                topTexture,
                sideTexture);

        getVariantBuilder(slab.get()).forAllStates(state -> ConfiguredModel.builder().modelFile(model).build());

        simpleBlockItem(slab.get(), unchecked(modLoc("block/" + slab.getId().getPath())));
    }

    private void shroomstem(RegistryObject<Block> block) {
        String name = block.getId().getPath();
        BlockModelBuilder model = models().cross(name, modLoc("block/" + name));
        model.renderType("minecraft:cutout");
        simpleBlock(block.get(), model);
        itemModels().withExistingParent(name, mcLoc("item/generated")).texture("layer0", modLoc("block/" + name));
    }

    private void hangingWart(RegistryObject<Block> block) {
        ModelFile[] stages = new ModelFile[3];
        for (int i = 0; i < 3; i++) {
            stages[i] = hangingCrop("warped_wart_stage" + i, modLoc("block/warped_wart_stage" + i));
        }
        getVariantBuilder(block.get()).forAllStates(state -> {
            int age = state.getValue(HangingWartBlock.AGE);
            return ConfiguredModel.builder().modelFile(stages[age == 0 ? 0 : age == 3 ? 2 : 1]).build();
        });
    }

    private BlockModelBuilder hangingCrop(String name, ResourceLocation texture) {
        BlockModelBuilder model = models().getBuilder(name)
                .texture("crop", texture)
                .texture("particle", "#crop");
        model.ao(false);
        model.renderType("minecraft:cutout");

        for (int x : new int[]{4, 12}) {
            var plane = model.element().from(x, 1, 0).to(x, 16, 16);
            plane.face(Direction.EAST).uvs(0, 0, 16, 16).texture("#crop").end();
            plane.face(Direction.WEST).uvs(0, 0, 16, 16).texture("#crop").end();
            plane.end();
        }

        for (int z : new int[]{4, 12}) {
            var plane = model.element().from(0, 1, z).to(16, 16, z);
            plane.face(Direction.NORTH).uvs(0, 0, 16, 16).texture("#crop").end();
            plane.face(Direction.SOUTH).uvs(0, 0, 16, 16).texture("#crop").end();
            plane.end();
        }
        return model;
    }

    private static ModelFile unchecked(ResourceLocation location) {
        return new ModelFile.UncheckedModelFile(location);
    }
}
