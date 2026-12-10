package xyz.nothing.yaldaitems.manager;


import net.fabricmc.fabric.api.event.player.UseItemCallback;
import xyz.nothing.yaldaitems.core.ItemManager;

public class ItemManagerImpl implements ItemManager {
    public void init() {
        UseItemCallback.EVENT.register((player, level, hand) -> {
            return null;
        });
    }
}
