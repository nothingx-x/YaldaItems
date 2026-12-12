package xyz.nothing.yaldaitems;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import xyz.nothing.yaldaitems.item.builtin.Anar;
import xyz.nothing.yaldaitems.listener.GreetingListener;
import xyz.nothing.yaldaitems.listener.WorldListener;
import xyz.nothing.yaldaitems.manager.ItemManagerImpl;
import xyz.nothing.yaldaitems.registry.ItemRegistry;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
public class YaldaItems implements ModInitializer {
    public static final String MOD_ID = "yalda-items";

    // This logger is used to write text to the console and the log file.
    // It is considered best practice to use your mod id as the logger's name.
    // That way, it's clear which mod wrote info, warnings, and errors.
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        // This code runs as soon as Minecraft is in a mod-load-ready state.
        // However, some things (like resources) may still be uninitialized.
        // Proceed with mild caution.

        LOGGER.info("Hello Yalda Items!");
        ItemRegistry itemRegistry = new ItemRegistry();
        ItemManagerImpl itemManager = new ItemManagerImpl(itemRegistry);

        itemRegistry.register(new Anar().build());
        // ItemGroup.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register(entries -> {
        // entries.add(ModItems.MY_CUSTOM_ITEM);
        // });

        YaldaComponents.initialize();
        itemManager.initialize();

        ServerTickEvents.END_SERVER_TICK.register(new WorldListener());
        ServerPlayerEvents.JOIN.register(new GreetingListener());
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
