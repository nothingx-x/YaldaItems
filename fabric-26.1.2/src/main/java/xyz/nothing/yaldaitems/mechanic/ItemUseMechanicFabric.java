package xyz.nothing.yaldaitems.mechanic;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import xyz.nothing.yaldaitems.core.ItemUseMechanic;
import xyz.nothing.yaldaitems.core.Priority;

public interface ItemUseMechanicFabric extends ItemUseMechanic<Player, Item> {
    @Override
    default void onUse(Ctx<Player, Item> ctx) {

    }
}
