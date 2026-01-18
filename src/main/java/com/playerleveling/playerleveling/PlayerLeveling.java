package com.playerleveling.playerleveling;

import com.playerleveling.playerleveling.LevelCommand.PlayerLevelCommand;
import com.playerleveling.playerleveling.LevelCommand.PlayerLeveladminCommand;
import com.playerleveling.playerleveling.api.PlayerLevelingAPI;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;

public final class PlayerLeveling extends JavaPlugin implements Listener {

    private static PlayerLeveling instance;

    private static PlayerLevelingAPI apiInstance;

    @Override
    public void onEnable() {
        // Plugin startup logic

        apiInstance = new PlayerLevelingAPI();

        instance = this;

        getConfig().options().copyDefaults();
        saveDefaultConfig();

        PlayerLevelingData.connectViaPlugin();

        if(!PlayerLevelingData.isConnected()){
            System.out.println("PlayerLevelling cant connect to sql. Disabling!");
            this.getServer().getPluginManager().disablePlugin(this);
        }

        getCommand("level").setExecutor(new PlayerLevelCommand());
        getCommand("leveladmin").setExecutor(new PlayerLeveladminCommand());
        getCommand("leveladmin").setTabCompleter(new PlayerLeveladminCommand());

        if(Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
            new PlayerLevellingPlaceholders().register();
        }

        this.getServer().getPluginManager().registerEvents(this, this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic

        instance = null;

        PlayerLevelingData.disconnect();
    }

    public static PlayerLeveling getInstance(){
        return instance;
    }

    @EventHandler
    public void PlayerJoin(PlayerJoinEvent e) {
        if(PlayerLevelingData.playerInDatabase(e.getPlayer().getUniqueId())) return;
        PlayerLevelingData.addPlayer(e.getPlayer().getUniqueId());
    }

    public static String getMessage(String path, OfflinePlayer player){

        return ChatColor.translateAlternateColorCodes('&', PlaceholderAPI.setPlaceholders(player, instance.getConfig().getString(path)));

    }

    public PlayerLevelingAPI getApiInstance(){
        return apiInstance;
    }
}
