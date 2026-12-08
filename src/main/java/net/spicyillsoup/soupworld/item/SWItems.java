package net.spicyillsoup.soupworld.item;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.MobBucketItem;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.spicyillsoup.soupworld.SoupWorld;
import net.spicyillsoup.soupworld.item.custom.StriderBucket;

public class SWItems
{
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, SoupWorld.MOD_ID);

    public static final RegistryObject<Item> BLACK_ASH =
            ITEMS.register("black_ash", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> IGNITE_INGOT =
            ITEMS.register("ignite_ingot", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> STRIDER_BUCKET = ITEMS.register("strider_bucket",
            () -> new StriderBucket(new Item.Properties().stacksTo(1)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
