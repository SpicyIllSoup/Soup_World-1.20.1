package net.spicyillsoup.soupworld.data;

import com.teamabnormals.blueprint.core.data.client.BlueprintItemModelProvider;
import net.minecraft.client.renderer.block.model.BlockModel;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.MinecartItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.spicyillsoup.soupworld.SoupWorld;
import net.spicyillsoup.soupworld.block.SWblocks;
import net.spicyillsoup.soupworld.item.SWItems;

import java.util.List;

/** Modelos de los items "planos". Los items de bloque los genera SWBlockStateProvider. */
public class SWItemModelProvider extends BlueprintItemModelProvider {

    public SWItemModelProvider(PackOutput output, String modId, ExistingFileHelper helper) {
        super(output, modId, helper);
    }

    @Override
    protected void registerModels() {
        FenceItem(SWblocks.ASHEN_NETHER_BRICKS_FENCE, SWblocks.ASHEN_NETHER_BRICKS);
        FenceItem(SWblocks.WARPED_NETHER_BRICKS_FENCE, SWblocks.WARPED_NETHER_BRICKS);
        FenceItem(SWblocks.CHARRED_FENCE, SWblocks.CHARRED_PLANKS);
        ButtonItem(SWblocks.CHARRED_BUTTON, SWblocks.CHARRED_PLANKS);
        for (RegistryObject<Item> item : List.of(
                SWItems.BLACK_ASH,
                SWItems.IGNITE_INGOT,
                SWItems.IGNITE_NUGGET,
                SWItems.STRIDER_BUCKET,
                SWItems.RIBS,
                SWItems.COOKED_RIBS,
                SWItems.SHROOMFRUIT,
                SWItems.SHROOMJUICE,
                SWItems.TWISTED_SHROOMFRUIT,
                SWItems.TWISTED_SHROOMJUICE,
                SWItems.GALLOPEDE_SHELL,
                SWItems.HOGLIN_TUSK,
                SWItems.WARPED_WART,
                SWItems.WARPED_SPORES,
                SWItems.WITHER_BONE,
                SWItems.WITHER_BONE_MEAL,
                SWItems.ASHEN_ARROW)) {
            String name = item.getId().getPath();
            withExistingParent(name, mcLoc("item/generated")).texture("layer0", modLoc("item/" + name));
        }

        getBuilder("world_chest")
                .parent(new ModelFile.UncheckedModelFile("builtin/entity"))
                .guiLight(BlockModel.GuiLight.FRONT)
                .transforms()
                    .transform(ItemDisplayContext.GUI)
                        .rotation(30, 45, 0).translation(0, 0, 0).scale(0.625F, 0.625F, 0.625F).end()
                    .transform(ItemDisplayContext.GROUND)
                        .rotation(0, 0, 0).translation(0, 3, 0).scale(0.25F, 0.25F, 0.25F).end()
                    .transform(ItemDisplayContext.HEAD)
                        .rotation(0, 180, 0).translation(0, 0, 0).scale(1, 1, 1).end()
                    .transform(ItemDisplayContext.FIXED)
                        .rotation(0, 180, 0).translation(0, 0, 0).scale(0.5F, 0.5F, 0.5F).end()
                    .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND)
                        .rotation(75, 315, 0).translation(0, 2.5F, 0).scale(0.375F, 0.375F, 0.375F).end()
                    .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND)
                        .rotation(0, 315, 0).translation(0, 0, 0).scale(0.4F, 0.4F, 0.4F).end()
                .end();
    }
    public void FenceItem(RegistryObject<Block> block, RegistryObject<Block> baseBlock){
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(), mcLoc("block/fence_inventory"))
                .texture("texture", new ResourceLocation(SoupWorld.MOD_ID, "block/" + ForgeRegistries.BLOCKS.getKey(baseBlock.get()).getPath()));
    }

    public void ButtonItem(RegistryObject<Block> block, RegistryObject<Block> baseBlock){
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(), mcLoc("block/button_inventory"))
                .texture("texture", new ResourceLocation(SoupWorld.MOD_ID, "block/" + ForgeRegistries.BLOCKS.getKey(baseBlock.get()).getPath()));
    }
}
