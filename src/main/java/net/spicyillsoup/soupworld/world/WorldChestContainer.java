package net.spicyillsoup.soupworld.world;

import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.spicyillsoup.soupworld.entity.WorldChestBlockEntity;

public class WorldChestContainer implements Container {
    private final SimpleContainer shared;
    private final WorldChestBlockEntity owner;

    public WorldChestContainer(SimpleContainer shared, WorldChestBlockEntity owner) {
        this.shared = shared;
        this.owner = owner;
    }

    public WorldChestBlockEntity getOwner() { return owner; }

    @Override public int getContainerSize() { return shared.getContainerSize(); }
    @Override public boolean isEmpty() { return shared.isEmpty(); }
    @Override public ItemStack getItem(int slot) { return shared.getItem(slot); }
    @Override public ItemStack removeItem(int slot, int amount) { return shared.removeItem(slot, amount); }
    @Override public ItemStack removeItemNoUpdate(int slot) { return shared.removeItemNoUpdate(slot); }
    @Override public void setItem(int slot, ItemStack stack) { shared.setItem(slot, stack); }
    @Override public void setChanged() { shared.setChanged(); }
    @Override public void clearContent() { shared.clearContent(); }

    @Override public boolean stillValid(Player player) { return Container.stillValidBlockEntity(owner, player); }
    @Override public void startOpen(Player player) { owner.startOpen(player); }
    @Override public void stopOpen(Player player) { owner.stopOpen(player); }
}
