package dev.drkvoid.utils;

import dev.drkvoid.DrStats;
import org.bukkit.entity.Player;

public class FoliaHelper {

    public static void runForPlayerNextTick(DrStats plugin, Player player, Runnable task) {
        player.getScheduler().runDelayed(plugin, scheduledTask -> task.run(), null, 1L);
    }

    public static void runAtPlayer(DrStats plugin, Player player, Runnable task) {
        player.getScheduler().run(plugin, scheduledTask -> task.run(), null);
    }
}