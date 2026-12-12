package xyz.nothing.yaldaitems.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import xyz.nothing.yaldaitems.YaldaComponents;
import xyz.nothing.yaldaitems.item.mechanic.ItemFinishUseMechanicFabric;
import xyz.nothing.yaldaitems.core.Mechanic;
import xyz.nothing.yaldaitems.core.YaldaItem;
import xyz.nothing.yaldaitems.item.mechanic.ItemUseMechanicFabric;

import java.util.Comparator;
import java.util.List;

public interface YaldaItemFabric extends YaldaItem<Item> {
    List<ItemUseMechanicFabric> getItemUseMechanic();

    List<ItemFinishUseMechanicFabric> getItemFinishUseMechanic();

    ResourceKey<Item> itemKey();

    default void handleUse(Mechanic.Ctx<Player, Item> ctx) {
        for (ItemUseMechanicFabric mechanic : getItemUseMechanic()) {
            mechanic.onUse(ctx);
        }
    }

    default void handleFinishUse(Mechanic.Ctx<Player, Item> ctx) {
        for (ItemFinishUseMechanicFabric mechanic : getItemFinishUseMechanic()) {
            mechanic.onFinishUse(ctx);
        }
    }

    @Override
    default Item createItem() {
        Item.Properties properties = new Item.Properties();

        properties.stacksTo(getMaxStackSize());
        properties.component(YaldaComponents.ITEM_INTERNAL_NAME, getInternalName());
        properties.component(DataComponents.CUSTOM_NAME, Component.literal(getDisplayName()));
        properties.setId(itemKey());

        Item item = new Item(properties);

        return item;
    }
}
