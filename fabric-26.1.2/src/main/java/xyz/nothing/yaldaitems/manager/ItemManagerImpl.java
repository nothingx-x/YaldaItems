package xyz.nothing.yaldaitems.manager;


import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import xyz.nothing.yaldaitems.YaldaComponents;
import xyz.nothing.yaldaitems.core.ItemManager;
import xyz.nothing.yaldaitems.core.Mechanic;
import xyz.nothing.yaldaitems.item.YaldaItemFabric;
import xyz.nothing.yaldaitems.registry.ItemRegistry;

public class ItemManagerImpl implements ItemManager<ItemStack> {
    private final ItemRegistry itemRegistry;

    public ItemManagerImpl(ItemRegistry itemRegistry) {
        this.itemRegistry = itemRegistry;
    }

    public void initialize() {
        UseItemCallback.EVENT.register((player, level, hand) -> {
            ItemStack itemStack = player.getActiveItem();
            if (itemStack == null || itemStack.is(Items.AIR)) {
                return InteractionResult.PASS;
            }

            YaldaItemFabric yaldaItem = findYaldaItem(itemStack);
            if (yaldaItem == null) {
                return InteractionResult.PASS;
            }

            yaldaItem.handleUse(new Mechanic.Ctx<>(player, itemStack));

            return InteractionResult.PASS;
        });
    }

    @Override
    public YaldaItemFabric findYaldaItem(ItemStack itemStack) {
        String internalName = itemStack.get(YaldaComponents.ITEM_INTERNAL_NAME);
        if (internalName == null) {
            return null;
        }

        return itemRegistry.getItem(internalName);
    }
}
