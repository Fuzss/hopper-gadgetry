package fuzs.hoppergadgetry.common.world.inventory;

import fuzs.puzzleslib.common.api.container.v1.ContainerTemplate;
import net.minecraft.core.NonNullList;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public class FilterContainer implements ContainerTemplate {
    private final NonNullList<ItemStack> items;
    private final Container owner;

    public FilterContainer(NonNullList<ItemStack> items, Container owner) {
        this.items = items;
        this.owner = owner;
    }

    @Override
    public int getContainerSize() {
        return this.items.size();
    }

    @Override
    public void setChanged() {
        this.owner.setChanged();
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }

    @Override
    public ItemStack getContainerItem(int slot) {
        return this.items.get(slot);
    }

    @Override
    public ItemStack removeContainerItem(int slot, int amount) {
        return ContainerHelper.removeItem(this.items, slot, amount);
    }

    @Override
    public ItemStack removeContainerItemNoUpdate(int slot) {
        return ContainerHelper.takeItem(this.items, slot);
    }

    @Override
    public void setContainerItem(int slot, ItemStack itemStack) {
        this.items.set(slot, itemStack);
    }
}
