package net.spicyillsoup.soupworld.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Mob;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.spicyillsoup.soupworld.SoupWorld;

@OnlyIn(Dist.CLIENT)
public class AlternateTextureLayer<T extends Mob, M extends EntityModel<T>> extends RenderLayer<T, M> {
    private final ResourceLocation texture;
    private final int oneIn;

    /** oneIn = 3 significa que 1 de cada 3 mobs usa la textura alternativa. */
    public AlternateTextureLayer(RenderLayerParent<T, M> parent, String texturePath, int oneIn) {
        super(parent);
        this.texture = new ResourceLocation(SoupWorld.MOD_ID, texturePath);
        this.oneIn = oneIn;
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int light, T entity,
                       float limbSwing, float limbSwingAmount, float partialTick,
                       float ageInTicks, float netHeadYaw, float headPitch) {
        if (entity.isInvisible()) return;
        if (AccessoryVariants.pick(entity.getUUID(), 4, oneIn - 1) != 0) return;

        renderColoredCutoutModel(this.getParentModel(), texture, poseStack, buffer, light, entity,
                1.0F, 1.0F, 1.0F);
    }
}