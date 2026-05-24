package com.joel.plug.teleportBow;

import com.joel.plug.teleportBow.commands.GiveCommand;
import com.joel.plug.teleportBow.listeners.TeleportBowListener;
import com.joel.plug.teleportBow.utility.BowUtils;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.java.JavaPlugin;

public final class TeleportBow extends JavaPlugin {
    public final NamespacedKey TPBOWKEY = new NamespacedKey(this, "tpbow");

    //hellna
    @Override
    public void onEnable() {

        getConfig().options().copyDefaults();
        saveDefaultConfig();

        getCommand("giveTpBow").setExecutor(new GiveCommand(this, new BowUtils(this)));
        getServer().getPluginManager().registerEvents(new TeleportBowListener(this, new BowUtils(this)), this);
    }

}
