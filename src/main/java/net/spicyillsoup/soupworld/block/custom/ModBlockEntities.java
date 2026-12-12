package net.spicyillsoup.soupworld.block.custom;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.spicyillsoup.soupworld.SoupWorld;
import net.spicyillsoup.soupworld.block.SWblocks;
import net.spicyillsoup.soupworld.entity.WorldChestBlockEntity;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, SoupWorld.MOD_ID);

    public static final RegistryObject<BlockEntityType<WorldChestBlockEntity>> WORLD_CHEST =
            BLOCK_ENTITIES.register("world_chest", () ->
                    BlockEntityType.Builder.of(WorldChestBlockEntity::new, SWblocks.WORLD_CHEST.get()).build(null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
