package net.spicyillsoup.soupworld.event;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.monster.Strider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.spicyillsoup.soupworld.SoupWorld;
import net.spicyillsoup.soupworld.item.SWItems;

@Mod.EventBusSubscriber(modid = SoupWorld.MOD_ID)
public class StriderBucketHandler {

    @SubscribeEvent
    public static void onInteract(PlayerInteractEvent.EntityInteract event) {
        if (!(event.getTarget() instanceof Strider strider)) return;
        if (!strider.isBaby() || !strider.isAlive()) return;

        Player player = event.getEntity();
        ItemStack held = player.getItemInHand(event.getHand());
        if (!held.is(Items.LAVA_BUCKET)) return;

        if (!event.getLevel().isClientSide()) {
            ItemStack bucket = new ItemStack(SWItems.STRIDER_BUCKET.get());
            CompoundTag entityTag = new CompoundTag();
            entityTag.putInt("Age", strider.getAge());
            entityTag.putFloat("Health", strider.getHealth());
            bucket.getOrCreateTag().put("EntityTag", entityTag);

            if (strider.hasCustomName()) {
                bucket.setHoverName(strider.getCustomName());
            }

            player.setItemInHand(event.getHand(),
                    ItemUtils.createFilledResult(held, player, bucket, false));
            player.level().playSound(null, strider.blockPosition(),
                    SoundEvents.BUCKET_FILL_LAVA, SoundSource.NEUTRAL, 1.0F, 1.0F);
            strider.discard();
        }

        event.setCancellationResult(InteractionResult.sidedSuccess(event.getLevel().isClientSide()));
        event.setCanceled(true);
    }
}