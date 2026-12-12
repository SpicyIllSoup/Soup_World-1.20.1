package net.spicyillsoup.soupworld.world;

import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.saveddata.SavedData;

public class WorldChestData extends SavedData {
    public static final int SIZE = 27;
    private final SimpleContainer container = new SimpleContainer(SIZE);

    public WorldChestData() {
        container.addListener(c -> setDirty());
    }

    public SimpleContainer getContainer() {
        return container;
    }

    public static WorldChestData load(CompoundTag tag) {
        WorldChestData data = new WorldChestData();
        NonNullList<ItemStack> items = NonNullList.withSize(SIZE, ItemStack.EMPTY);
        ContainerHelper.loadAllItems(tag, items);
        for (int i = 0; i < SIZE; i++) data.container.setItem(i, items.get(i));
        return data;
    }

    @Override
    public CompoundTag save(CompoundTag tag) {
        NonNullList<ItemStack> items = NonNullList.withSize(SIZE, ItemStack.EMPTY);
        for (int i = 0; i < SIZE; i++) items.set(i, container.getItem(i));
        ContainerHelper.saveAllItems(tag, items);
        return tag;
    }

    public static WorldChestData get(MinecraftServer server) {
        return server.overworld().getDataStorage()
                .computeIfAbsent(WorldChestData::load, WorldChestData::new, "soupworld_world_chest");
    }
}
