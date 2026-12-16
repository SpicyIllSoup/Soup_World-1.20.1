package net.spicyillsoup.soupworld;

import com.mojang.logging.LogUtils;
import com.teamabnormals.blueprint.core.registry.BlueprintBoatTypes;
import net.minecraft.core.Position;
import net.minecraft.core.dispenser.AbstractProjectileDispenseBehavior;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.spicyillsoup.soupworld.block.SWBlocks;
import net.spicyillsoup.soupworld.block.custom.SWBlockEntities;
import net.spicyillsoup.soupworld.effect.SWEffects;
import net.spicyillsoup.soupworld.entity.AshenArrow;
import net.spicyillsoup.soupworld.entity.SWEntities;
import net.spicyillsoup.soupworld.item.CreativeTab;
import net.spicyillsoup.soupworld.item.PotionBrewingRecipe;
import net.spicyillsoup.soupworld.item.SWItems;
import net.spicyillsoup.soupworld.loot.SWLootModifiers;
import net.spicyillsoup.soupworld.worldgen.SWFeatures;
import org.slf4j.Logger;
import com.teamabnormals.blueprint.core.util.registry.RegistryHelper;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(SoupWorld.MOD_ID)
public class SoupWorld
{
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "soupworld";
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();

    public static final String VANILLA_BACKPORT_ID = "vanillabackport";

    public static boolean hasVanillaBackport() {
        return ModList.get().isLoaded(VANILLA_BACKPORT_ID);
    }

    public static final RegistryHelper REGISTRY_HELPER = new RegistryHelper(MOD_ID);

    public SoupWorld(FMLJavaModLoadingContext context)
    {
        IEventBus modEventBus = context.getModEventBus();

        CreativeTab.register(modEventBus);
        SWBlocks.register(modEventBus);
        SWItems.register(modEventBus);
        SWBlockEntities.register(modEventBus);
        SWEntities.register(modEventBus);
        SWEffects.register(modEventBus);
        SWLootModifiers.register(modEventBus);
        BlueprintBoatTypes.registerType(SWItems.CHARRED_BOAT_TYPE,
                SWItems.CHARRED_BOAT::get, SWItems.CHARRED_CHEST_BOAT::get,
                SWBlocks.CHARRED_PLANKS::get, false);
        SWFeatures.register(modEventBus);

        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        // Register our mod's ForgeConfigSpec so that Forge can create and load the config file for us
        //context.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {
        DispenserBlock.registerBehavior(SWItems.ASHEN_ARROW.get(), new AbstractProjectileDispenseBehavior() {
            @Override
            protected Projectile getProjectile(Level level, Position position, ItemStack stack) {
                AshenArrow arrow = new AshenArrow(level, position.x(), position.y(), position.z());
                arrow.pickup = AbstractArrow.Pickup.ALLOWED;
                return arrow;
            }
        });
        BrewingRecipeRegistry.addRecipe(new PotionBrewingRecipe(Potions.AWKWARD, SWItems.WARPED_SPORES.get(), SWEffects.INFESTED_POTION.get()));
        BrewingRecipeRegistry.addRecipe(new PotionBrewingRecipe(SWEffects.INFESTED_POTION.get(), Items.REDSTONE, SWEffects.LONG_INFESTED_POTION.get()));
    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event)
    {
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event)
    {
    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents
    {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event)
        {
        }
    }
}
