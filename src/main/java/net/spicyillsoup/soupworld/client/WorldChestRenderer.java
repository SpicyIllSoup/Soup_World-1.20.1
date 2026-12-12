package net.spicyillsoup.soupworld.client;

import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.ChestRenderer;
import net.minecraft.client.resources.model.Material;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.spicyillsoup.soupworld.SoupWorld;
import net.spicyillsoup.soupworld.entity.WorldChestBlockEntity;

@OnlyIn(Dist.CLIENT)
public class WorldChestRenderer extends ChestRenderer<WorldChestBlockEntity> {
    private static final Material MATERIAL = new Material(Sheets.CHEST_SHEET,
            new ResourceLocation(SoupWorld.MOD_ID, "entity/chest/world_chest"));

    public WorldChestRenderer(BlockEntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    protected Material getMaterial(WorldChestBlockEntity blockEntity, ChestType chestType) {
        return MATERIAL;
    }
}
