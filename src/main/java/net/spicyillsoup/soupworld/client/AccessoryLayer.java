package net.spicyillsoup.soupworld.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.entity.Mob;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.spicyillsoup.soupworld.SoupWorld;

import java.util.ArrayList;
import java.util.List;

@OnlyIn(Dist.CLIENT)
public class AccessoryLayer<T extends Mob, M extends EntityModel<T>> extends RenderLayer<T, M> {
    private static final int MAX_VARIANTS = 32;

    private final String folder;
    private List<ResourceLocation> heads, torsos, legs;   // se descubren en el primer uso

    public AccessoryLayer(RenderLayerParent<T, M> parent, String mobFolder) {
        super(parent);
        this.folder = mobFolder;
    }

    /** Busca slot_1.png, slot_2.png... hasta que falte uno. */
    private List<ResourceLocation> discover(String slot) {
        ResourceManager manager = Minecraft.getInstance().getResourceManager();
        List<ResourceLocation> found = new ArrayList<>();
        for (int i = 1; i <= MAX_VARIANTS; i++) {
            ResourceLocation location = new ResourceLocation(SoupWorld.MOD_ID,
                    "textures/entity/" + folder + "/accessories/" + slot + i + ".png");
            if (manager.getResource(location).isEmpty()) break;
            found.add(location);
        }
        return found;
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int light, T entity,
                       float limbSwing, float limbSwingAmount, float partialTick,
                       float ageInTicks, float netHeadYaw, float headPitch) {
        if (entity.isInvisible()) return;
        if (heads == null) {
            heads = discover("headwear");
            torsos = discover("torso");
            legs = discover("leggings");
        }
        draw(heads, 1, poseStack, buffer, light, entity);
        draw(torsos, 2, poseStack, buffer, light, entity);
        draw(legs, 3, poseStack, buffer, light, entity);
    }

    private void draw(List<ResourceLocation> options, int salt, PoseStack poseStack,
                      MultiBufferSource buffer, int light, T entity) {
        if (options.isEmpty()) return;
        int choice = AccessoryVariants.pick(entity.getUUID(), salt, options.size());
        if (choice == 0) return;
        renderColoredCutoutModel(this.getParentModel(), options.get(choice - 1),
                poseStack, buffer, light, entity, 1.0F, 1.0F, 1.0F);
    }
}
