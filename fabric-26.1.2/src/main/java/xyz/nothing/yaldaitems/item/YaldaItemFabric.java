package xyz.nothing.yaldaitems.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import xyz.nothing.yaldaitems.YaldaComponents;
import xyz.nothing.yaldaitems.core.Mechanic;
import xyz.nothing.yaldaitems.core.YaldaItem;
import xyz.nothing.yaldaitems.item.mechanic.ItemUseMechanicFabric;

import java.util.List;

public interface YaldaItemFabric extends YaldaItem<ItemStack> {
    List<ItemUseMechanicFabric> getItemUseMechanic();

    default void handleUse(Mechanic.Ctx<Player, ItemStack> ctx) {
        for (ItemUseMechanicFabric mechanic : getItemUseMechanic()) {
            mechanic.onUse(ctx);
        }
    }

    @Override
    default ItemStack createItemStack() {
        Item.Properties properties = new Item.Properties();

        properties.stacksTo(getMaxStackSize());
        properties.component(YaldaComponents.ITEM_INTERNAL_NAME, getInternalName());

        Item item = new Item(properties);
        ItemStack stack = new ItemStack(item);

        return stack;
    };
}
