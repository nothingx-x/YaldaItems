package xyz.nothing.yaldaitems.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import xyz.nothing.yaldaitems.YaldaComponents;
import xyz.nothing.yaldaitems.item.mechanic.ItemFinishUseMechanicFabric;
import xyz.nothing.yaldaitems.core.mechanic.Mechanic;
import xyz.nothing.yaldaitems.core.YaldaItem;
import xyz.nothing.yaldaitems.item.mechanic.ItemUseMechanicFabric;

import java.util.List;

public interface YaldaItemFabric extends YaldaItem<Item> {
    List<ItemUseMechanicFabric> getItemUseMechanic();

    List<ItemFinishUseMechanicFabric> getItemFinishUseMechanic();

    ResourceKey<Item> itemKey();

    void handleUse(Mechanic.Ctx<Player, Item> ctx);

    void handleFinishUse(Mechanic.Ctx<Player, Item> ctx);
}
