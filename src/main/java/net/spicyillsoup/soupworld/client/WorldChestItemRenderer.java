package net.spicyillsoup.soupworld.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.teamabnormals.blueprint.common.item.BEWLRBlockItem;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.spicyillsoup.soupworld.SoupWorld;
import net.spicyillsoup.soupworld.block.SWblocks;
import net.spicyillsoup.soupworld.entity.WorldChestBlockEntity;

@OnlyIn(Dist.CLIENT)
public class WorldChestItemRenderer extends BlockEntityWithoutLevelRenderer {
    private final BlockEntityRenderDispatcher dispatcher;
    private WorldChestBlockEntity blockEntity;

    public WorldChestItemRenderer(BlockEntityRenderDispatcher dispatcher, EntityModelSet modelSet) {
        super(dispatcher, modelSet);
        this.dispatcher = dispatcher;
    }

    public static BEWLRBlockItem.LazyBEWLR lazy() {
        return new BEWLRBlockItem.LazyBEWLR(WorldChestItemRenderer::new);
    }

    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext context, PoseStack poseStack,
                             MultiBufferSource buffer, int light, int overlay) {
        if (blockEntity == null) {
            blockEntity = new WorldChestBlockEntity(BlockPos.ZERO, SWblocks.WORLD_CHEST.get().defaultBlockState());
        }
        dispatcher.renderItem(blockEntity, poseStack, buffer, light, overlay);
    }
}
