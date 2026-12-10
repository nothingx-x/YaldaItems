package xyz.nothing.yaldaitems.item;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import xyz.nothing.yaldaitems.YaldaComponents;
import xyz.nothing.yaldaitems.core.Mechanic;
import xyz.nothing.yaldaitems.core.YaldaItem;
import xyz.nothing.yaldaitems.item.mechanic.ItemUseMechanicFabric;

import java.util.List;

public class YaldaItemFabricImpl implements YaldaItemFabric {
    @Override
    public List<ItemUseMechanicFabric> getItemUseMechanic() {
        return List.of();
    }

    @Override
    public String getInternalName() {
        return "";
    }

    @Override
    public String getDisplayName() {
        return "";
    }

    @Override
    public int getMaxStackSize() {
        return 0;
    }

    @Override
    public List<Mechanic> getMechanics() {
        return List.of();
    }
}
