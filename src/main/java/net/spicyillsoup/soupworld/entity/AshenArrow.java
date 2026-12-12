package net.spicyillsoup.soupworld.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.spicyillsoup.soupworld.item.SWItems;

public class AshenArrow extends AbstractArrow {
    public AshenArrow(EntityType<? extends AshenArrow> type, Level level) {
        super(type, level);
    }

    public AshenArrow(Level level, LivingEntity shooter) {
        super(ModEntities.ASHEN_ARROW.get(), shooter, level);
    }

    public AshenArrow(Level level, double x, double y, double z) {
        super(ModEntities.ASHEN_ARROW.get(), x, y, z, level);
    }

    @Override
    protected ItemStack getPickupItem() {
        return new ItemStack(SWItems.ASHEN_ARROW.get());
    }

    @Override
    protected void doPostHurtEffects(LivingEntity target) {
        super.doPostHurtEffects(target);
        // Aquí va el efecto al impactar. Ejemplo:
        // target.addEffect(new MobEffectInstance(MobEffects.GLOWING, 100), this.getEffectSource());
    }
}
