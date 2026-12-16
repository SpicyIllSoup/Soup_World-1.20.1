package net.spicyillsoup.soupworld.item;

import com.teamabnormals.blueprint.common.item.BlueprintBoatItem;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.item.SignItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.spicyillsoup.soupworld.SoupWorld;
import net.spicyillsoup.soupworld.block.SWBlocks;
import net.spicyillsoup.soupworld.item.custom.AshenArrowItem;
import net.spicyillsoup.soupworld.item.custom.DrinkableItem;
import net.spicyillsoup.soupworld.item.custom.StriderBucket;
import net.spicyillsoup.soupworld.item.custom.WitherBoneMeal;

public class SWItems
{
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, SoupWorld.MOD_ID);

    public static final RegistryObject<Item> BLACK_ASH = ITEMS.register("black_ash",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> IGNITE_INGOT = ITEMS.register("ignite_ingot",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> IGNITE_NUGGET = ITEMS.register("ignite_nugget",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> STRIDER_BUCKET = ITEMS.register("strider_bucket",
            () -> new StriderBucket(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> RIBS = ITEMS.register("ribs",
            () -> new Item(new Item.Properties().food(SWFoods.RIBS)));
    public static final RegistryObject<Item> COOKED_RIBS = ITEMS.register("cooked_ribs",
            () -> new Item(new Item.Properties().food(SWFoods.COOKED_RIBS)));
    public static final RegistryObject<Item> SHROOMFRUIT = ITEMS.register("shroomfruit",
            () -> new Item(new Item.Properties().food(SWFoods.SHROOMFRUIT)));
    public static final RegistryObject<Item> TWISTED_SHROOMFRUIT = ITEMS.register("twisted_shroomfruit",
            () -> new Item(new Item.Properties().food(SWFoods.TWISTED_SHROOMFRUIT)));
    public static final RegistryObject<Item> GALLOPEDE_SHELL = ITEMS.register("gallopede_shell",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> HOGLIN_TUSK = ITEMS.register("hoglin_tusk",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> WARPED_WART = ITEMS.register("warped_wart",
            () -> new ItemNameBlockItem(SWBlocks.WARPED_WART.get(), new Item.Properties()));
    public static final RegistryObject<Item> WARPED_SPORES = ITEMS.register("warped_spores",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> WITHER_BONE = ITEMS.register("wither_bone",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> WITHER_BONE_MEAL = ITEMS.register("wither_bone_meal",
            () -> new WitherBoneMeal(new Item.Properties()));
    public static final RegistryObject<Item> ASHEN_ARROW = ITEMS.register("ashen_arrow",
            () -> new AshenArrowItem(new Item.Properties()));
    public static final RegistryObject<Item> SHROOMJUICE = ITEMS.register("shroomjuice",
            () -> new DrinkableItem(new Item.Properties().food(SWFoods.SHROOMJUICE).stacksTo(16)));
    public static final RegistryObject<Item> TWISTED_SHROOMJUICE = ITEMS.register("twisted_shroomjuice",
            () -> new DrinkableItem(new Item.Properties().food(SWFoods.TWISTED_SHROOMJUICE).stacksTo(16)));
    public static final RegistryObject<Item> GALLOPEDE_SHELL_HELMET = ITEMS.register("gallopede_shell_helmet",
            () -> new ArmorItem(SWArmorMaterials.GALLOPEDE, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final ResourceLocation CHARRED_BOAT_TYPE = new ResourceLocation(SoupWorld.MOD_ID, "charred");

    public static final RegistryObject<Item> CHARRED_BOAT = ITEMS.register("charred_boat",
            () -> new BlueprintBoatItem(false, CHARRED_BOAT_TYPE, new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> CHARRED_CHEST_BOAT = ITEMS.register("charred_chest_boat",
            () -> new BlueprintBoatItem(true, CHARRED_BOAT_TYPE, new Item.Properties().stacksTo(1)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
