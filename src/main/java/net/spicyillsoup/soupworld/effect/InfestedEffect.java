package net.spicyillsoup.soupworld.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class InfestedEffect extends MobEffect {
    public static final UUID MODIFIER_ID = UUID.fromString("5f0e1b2c-3d4a-4e6b-9a7c-1b2d3e4f5a6b");
    private static final double MIN_MAX_HEALTH = 2.0D;

    public InfestedEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    public static double maxHealthWithoutInfestation(AttributeInstance attribute) {
        double base = attribute.getBaseValue();
        for (AttributeModifier m : attribute.getModifiers()) {
            if (!m.getId().equals(MODIFIER_ID) && m.getOperation() == AttributeModifier.Operation.ADDITION) {
                base += m.getAmount();
            }
        }
        double value = base;
        for (AttributeModifier m : attribute.getModifiers()) {
            if (!m.getId().equals(MODIFIER_ID) && m.getOperation() == AttributeModifier.Operation.MULTIPLY_BASE) {
                value += base * m.getAmount();
            }
        }
        for (AttributeModifier m : attribute.getModifiers()) {
            if (!m.getId().equals(MODIFIER_ID) && m.getOperation() == AttributeModifier.Operation.MULTIPLY_TOTAL) {
                value *= 1.0D + m.getAmount();
            }
        }
        return value;
    }

    public static double maxInfestable(AttributeInstance attribute) {
        return Math.max(0.0D, maxHealthWithoutInfestation(attribute) - MIN_MAX_HEALTH);
    }

    public static double lostHealth(AttributeInstance attribute) {
        AttributeModifier modifier = attribute.getModifier(MODIFIER_ID);
        return modifier == null ? 0.0D : -modifier.getAmount();
    }

    private static void setLost(AttributeInstance attribute, double lost) {
        if (Math.abs(lostHealth(attribute) - lost) < 1.0E-4D) return;
        attribute.removeModifier(MODIFIER_ID);
        if (lost > 0.0D) {
            attribute.addTransientModifier(new AttributeModifier(
                    MODIFIER_ID, "Infestation", -lost, AttributeModifier.Operation.ADDITION));
        }
    }

    public static void infest(LivingEntity entity, float damage) {
        AttributeInstance maxHealth = entity.getAttribute(Attributes.MAX_HEALTH);
        if (maxHealth == null) return;
        setLost(maxHealth, Math.min(lostHealth(maxHealth) + damage, maxInfestable(maxHealth)));
    }

    private static void clamp(LivingEntity entity) {
        AttributeInstance maxHealth = entity.getAttribute(Attributes.MAX_HEALTH);
        if (maxHealth == null) return;
        double allowed = maxInfestable(maxHealth);
        if (lostHealth(maxHealth) > allowed + 1.0E-4D) {
            setLost(maxHealth, allowed);
        }
        if (entity.getHealth() > entity.getMaxHealth()) {
            entity.setHealth(entity.getMaxHealth());
        }
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        if (!entity.level().isClientSide) clamp(entity);
    }

    @Override
    public void removeAttributeModifiers(LivingEntity entity, AttributeMap attributes, int amplifier) {
        super.removeAttributeModifiers(entity, attributes, amplifier);
        AttributeInstance maxHealth = attributes.getInstance(Attributes.MAX_HEALTH);
        if (maxHealth != null) maxHealth.removeModifier(MODIFIER_ID);
        if (entity.getHealth() > entity.getMaxHealth()) entity.setHealth(entity.getMaxHealth());
    }

    @Override
    public List<ItemStack> getCurativeItems() {
        return new ArrayList<>();
    }
}
