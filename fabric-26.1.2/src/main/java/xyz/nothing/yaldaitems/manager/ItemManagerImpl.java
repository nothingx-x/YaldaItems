package xyz.nothing.yaldaitems.manager;


import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import xyz.nothing.yaldaitems.YaldaComponents;
import xyz.nothing.yaldaitems.YaldaItems;
import xyz.nothing.yaldaitems.core.ItemManager;
import xyz.nothing.yaldaitems.core.Mechanic;
import xyz.nothing.yaldaitems.event.ItemFinishUsingCallback;
import xyz.nothing.yaldaitems.item.YaldaItemFabric;
import xyz.nothing.yaldaitems.registry.ItemRegistry;

public class ItemManagerImpl implements ItemManager<ItemStack, Item> {
    private final ItemRegistry itemRegistry;

    public ItemManagerImpl(ItemRegistry itemRegistry) {
        this.itemRegistry = itemRegistry;
    }

    public void initialize() {
        for (YaldaItemFabric item : itemRegistry.all()) {
            Registry.register(BuiltInRegistries.ITEM, item.itemKey(), item.createItemStack());
        }

        UseItemCallback.EVENT.register((player, level, hand) -> {
            ItemStack itemStack = player.getActiveItem();
            if (itemStack == null || itemStack.is(Items.AIR)) {
                return InteractionResult.PASS;
            }

            YaldaItemFabric yaldaItem = findYaldaItem(itemStack);
            if (yaldaItem == null) {
                return InteractionResult.PASS;
            }

            yaldaItem.handleUse(new Mechanic.Ctx<>(player, itemStack.getItem()));

            return InteractionResult.PASS;
        });

        ItemFinishUsingCallback.EVENT.register((player, stack) -> {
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
