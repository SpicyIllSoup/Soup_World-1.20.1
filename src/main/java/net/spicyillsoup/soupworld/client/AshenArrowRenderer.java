package net.spicyillsoup.soupworld.client;

import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.spicyillsoup.soupworld.SoupWorld;
import net.spicyillsoup.soupworld.entity.AshenArrow;

public class AshenArrowRenderer extends ArrowRenderer<AshenArrow> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(SoupWorld.MOD_ID, "textures/entity/projectiles/ashen_arrow.png");

    public AshenArrowRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(AshenArrow entity) {
        return TEXTURE;
    }
}
