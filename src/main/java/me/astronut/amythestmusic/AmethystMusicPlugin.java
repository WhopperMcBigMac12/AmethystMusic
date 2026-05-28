package me.astronut.amythestmusic;

import org.bukkit.plugin.java.JavaPlugin;

public class AmethystMusicPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("AmethystMusic enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("AmethystMusic disabled!");
    }
}