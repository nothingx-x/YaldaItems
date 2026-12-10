package xyz.nothing.yaldaitems.listener;


import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import xyz.nothing.yaldaitems.YaldaItems;
import xyz.nothing.yaldaitems.data.YaldaWorldData;

import java.io.IOException;

public class GreetingListener implements ServerPlayerEvents.Join{
    private final static Logger LOGGER = LoggerFactory.getLogger(YaldaItems.MOD_ID);

    @Override
    public void onJoin(@NonNull ServerPlayer player) {
        try (ServerLevel level = player.level()) {
            MinecraftServer server = level.getServer();
            YaldaWorldData data = YaldaWorldData.get(server);
            if (data.isGreeted()) {
                return;
            }
            player.sendSystemMessage(Component.literal("Yalda Mobarak!"));
            data.setGreeted(true);
        } catch (IOException e) {
            LOGGER.error("Failed to send greeting", e);
        }
        ;
    }
}
