package xyz.nothing.yaldaitems.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import xyz.nothing.yaldaitems.YaldaComponents;
import xyz.nothing.yaldaitems.YaldaItems;
import xyz.nothing.yaldaitems.core.ItemFinishUseMechanic;
import xyz.nothing.yaldaitems.core.Mechanic;
import xyz.nothing.yaldaitems.core.YaldaItem;
import xyz.nothing.yaldaitems.item.mechanic.ItemFinishUseMechanicFabric;
import xyz.nothing.yaldaitems.item.mechanic.ItemUseMechanicFabric;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class YaldaItemFabricImpl implements YaldaItemFabric {
    protected final String internalName;
    protected String displayName;
    protected int maxStackSize = 64;
    protected ResourceKey<Item> itemKey;
    protected List<Mechanic> mechanics = new ArrayList<>();
    protected List<ItemUseMechanicFabric> itemUseMechanicFabrics = new ArrayList<>();

    public YaldaItemFabricImpl(String internalName) {
        this.internalName = internalName;
        this.itemKey = ResourceKey.create(Registries.ITEM, YaldaItems.id(getInternalName()));
    }

    @Override
    public String getInternalName() {
        return internalName;
    }

    @Override
    public String getDisplayName() {
        return displayName;
    }

    @Override
    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    @Override
    public int getMaxStackSize() {
        return maxStackSize;
    }

    @Override
    public void setMaxStackSize(int maxStackSize) {

    }

    @Override
    public List<Mechanic> getMechanics() {
        return mechanics;
    }

    @Override
    public void addMechanic(Mechanic mechanic) {
        mechanics.add(mechanic);
    }

    @Override
    public ResourceKey<Item> itemKey() {
        return itemKey;
    }

    @Override
    public void setup() {
        getMechanics().sort(Comparator
                .comparingInt(mechanic -> mechanic.getPriority().ordinal())
        );

        itemUseMechanicFabrics = getMechanics().stream()
                .filter(mechanic -> mechanic instanceof ItemFinishUseMechanicFabric)
                .map(mechanic -> (ItemUseMechanicFabric) mechanic)
                .toList();
    }

    @Override
    public List<ItemUseMechanicFabric> getItemUseMechanic() {
        return itemUseMechanicFabrics;
    }

    @Override
    public List<ItemFinishUseMechanicFabric> getItemFinishUseMechanic() {
        return List.of();
    }
}
