package net.spicyillsoup.soupworld.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.spicyillsoup.soupworld.SoupWorld;
import net.spicyillsoup.soupworld.block.SWblocks;

public class CreativeTab {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MOD_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SoupWorld.MOD_ID);

    public static final RegistryObject<CreativeModeTab> MOD_TAB = CREATIVE_MOD_TABS.register("mod_tab",
            ()-> CreativeModeTab.builder().icon(()-> new ItemStack(SWItems.BLACK_ASH.get()))
                    .title(Component.translatable("creativetab.mod_tab"))
                    .displayItems(((itemDisplayParameters, output) -> {
                        output.accept(SWItems.BLACK_ASH.get());
                        output.accept(SWblocks.BLACK_ASH_BLOCK.get());
                        output.accept(SWblocks.BOOMSTONE.get());
                        output.accept(SWblocks.UMBRAL_WART_BLOCK.get());
                        output.accept(SWblocks.UMBRAL_NYLIUM.get());
                        output.accept(SWblocks.TWISTED_SHROOMLIGHT.get());
                        output.accept(SWblocks.RAW_IGNITE.get());
                        output.accept(SWblocks.GLOWING_OBSIDIAN.get());
                        output.accept(SWItems.IGNITE_INGOT.get());
                        output.accept(SWItems.STRIDER_BUCKET.get());
                    }))
                    .build());
    public static void register (IEventBus eventBus)
    {
        CREATIVE_MOD_TABS.register(eventBus);
    }
}
