package net.spicyillsoup.soupworld.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.gui.overlay.ForgeGui;
import net.minecraftforge.client.gui.overlay.IGuiOverlay;
import net.spicyillsoup.soupworld.SoupWorld;
import net.spicyillsoup.soupworld.effect.InfestedEffect;

@OnlyIn(Dist.CLIENT)
public class InfestedHeartsOverlay implements IGuiOverlay {
    private static final ResourceLocation HEART =
            new ResourceLocation(SoupWorld.MOD_ID, "textures/gui/infested_heart.png");

    @Override
    public void render(ForgeGui gui, GuiGraphics graphics, float partialTick, int width, int height) {
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (player == null || mc.options.hideGui || !mc.gameMode.canHurtPlayer()) return;

        AttributeInstance attribute = player.getAttribute(Attributes.MAX_HEALTH);
        if (attribute == null) return;

        double lost = Math.min(InfestedEffect.lostHealth(attribute), InfestedEffect.maxInfestable(attribute));
        if (lost <= 0.0D) return;

        int maxHP = Mth.ceil(player.getMaxHealth());
        int absorptionHP = Mth.ceil(player.getAbsorptionAmount());
        int startHP = maxHP + absorptionHP;
        int endHP = startHP + Mth.ceil(lost);

        int rows = Mth.ceil((player.getMaxHealth() + absorptionHP) / 2.0F / 10.0F);
        int rowHeight = Math.max(10 - (rows - 2), 3);
        int left = width / 2 - 91;
        int top = height - 39;

        for (int heart = startHP / 2; heart <= (endHP - 1) / 2; heart++) {
            boolean leftHalf = 2 * heart >= startHP && 2 * heart < endHP;
            boolean rightHalf = 2 * heart + 1 >= startHP && 2 * heart + 1 < endHP;
            int x = left + (heart % 10) * 8;
            int y = top - (heart / 10) * rowHeight;

            if (leftHalf && rightHalf) {
                graphics.blit(HEART, x, y, 0, 0, 9, 9, 9, 9);          // corazón entero
            } else if (leftHalf) {
                graphics.blit(HEART, x, y, 0, 0, 5, 9, 9, 9);          // mitad izquierda
            } else if (rightHalf) {
                graphics.blit(HEART, x + 5, y, 5, 0, 4, 9, 9, 9);      // mitad derecha
            }
        }
    }
}