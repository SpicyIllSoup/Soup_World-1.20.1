package net.spicyillsoup.soupworld.client;

import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.spicyillsoup.soupworld.SoupWorld;
import net.spicyillsoup.soupworld.block.SWBlocks;
import net.spicyillsoup.soupworld.block.custom.ModBlockEntities;
import net.spicyillsoup.soupworld.entity.ModEntities;

@Mod.EventBusSubscriber(modid = SoupWorld.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientSetup {
    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ModBlockEntities.WORLD_CHEST.get(), WorldChestRenderer::new);
        event.registerEntityRenderer(ModEntities.ASHEN_ARROW.get(), AshenArrowRenderer::new);
    }
    @SuppressWarnings({"unchecked", "rawtypes"})
    @SubscribeEvent
    public static void addLayers(EntityRenderersEvent.AddLayers event) {
        LivingEntityRenderer piglin = event.getRenderer(EntityType.PIGLIN);
        if (piglin != null) piglin.addLayer(new AccessoryLayer(piglin, "piglin"));

        LivingEntityRenderer hoglin = event.getRenderer(EntityType.HOGLIN);
        if (hoglin != null) hoglin.addLayer(new AlternateTextureLayer(hoglin, "textures/entity/hoglin/business_hoglin.png", 3));
    }
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ItemBlockRenderTypes.setRenderLayer(SWBlocks.CRIMSON_ROOT_THATCH.get(), RenderType.cutoutMipped());
            ItemBlockRenderTypes.setRenderLayer(SWBlocks.WARPED_ROOT_THATCH.get(), RenderType.cutoutMipped());
            Sheets.addWoodType(SWBlocks.CHARRED);
        });
    }
    @SubscribeEvent
    public static void registerOverlays(RegisterGuiOverlaysEvent event) {
        event.registerAbove(VanillaGuiOverlay.PLAYER_HEALTH.id(), "infested_hearts", new InfestedHeartsOverlay());
    }
}
