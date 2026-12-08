package net.spicyillsoup.soupworld.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.monster.Strider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MobBucketItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.Fluids;

import javax.annotation.Nullable;

public class StriderBucket extends MobBucketItem {

    public StriderBucket(Properties properties) {
        super(() -> EntityType.STRIDER, () -> Fluids.LAVA, () -> SoundEvents.BUCKET_EMPTY_LAVA, properties);
    }

    @Override
    public void checkExtraContent(@Nullable Player player, Level level, ItemStack stack, BlockPos pos) {
        if (level instanceof ServerLevel serverLevel) {
            Strider strider = EntityType.STRIDER.spawn(serverLevel, stack, null, pos, MobSpawnType.BUCKET, true, false);

            if (strider != null) {
                CompoundTag tag = stack.getTag();
                boolean hasSavedAge = tag != null
                        && tag.contains("EntityTag", 10)
                        && tag.getCompound("EntityTag").contains("Age");
                if (!hasSavedAge) {
                    strider.setAge(-24000); // bebé
                }
            }
            level.gameEvent(player, GameEvent.ENTITY_PLACE, pos);
        }
    }
}