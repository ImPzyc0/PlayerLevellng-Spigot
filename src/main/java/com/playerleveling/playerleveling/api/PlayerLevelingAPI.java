package com.playerleveling.playerleveling.api;

import com.playerleveling.playerleveling.PlayerLeveling;
import com.playerleveling.playerleveling.PlayerLevelingData;
import com.playerleveling.playerleveling.levelEvent.PlayerLevelUpEvent;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.UUID;

public class PlayerLevelingAPI {

    //API Methods:
    //addExp
    //takeExp
    //setExp
    //getExp
    //getLevel

    public void addExp(UUID id, double exp){
        PlayerLevelingData.setExp(id, PlayerLevelingData.getExp(id)+exp);
    }

    public void takeExp(UUID id, double exp){
        PlayerLevelingData.setExp(id, PlayerLevelingData.getExp(id)-exp);
    }

    public void setExp(UUID id, double exp){
        PlayerLevelingData.setExp(id,exp);
    }

    public double getExp(UUID id){
        return PlayerLevelingData.getExp(id);
    }

    public int getLevel(UUID id){

        return PlayerLevelingData.getLevel(id);
    }

    public int getNextLevel(UUID id){ // returns the max level if reached
        return PlayerLevelingData.getNextLevel(id);
    }

    //Methods used only by the Plugin itself, can also be used in the api

    public double getActualLevelExp(UUID id){
        return PlayerLevelingData.calculateExpAtLevel(PlayerLevelingData.getExp(id));
    }

    public double getRemainingExp(UUID id){

        return PlayerLevelingData.calculateExpOverLevel(PlayerLevelingData.getExp(id));
    }

    public void internalPlayerLevelUpEvent(UUID id, int level){

        //Fire new spigot event

        PlayerLevelUpEvent event = new PlayerLevelUpEvent(id, level);
        Bukkit.getPluginManager().callEvent(event);

        FileConfiguration config = PlayerLeveling.getInstance().getConfig();

        if(config.getString("broadcasts-on-level."+ level) != null){ //Broadcast
            Bukkit.broadcastMessage(PlayerLeveling.getMessage("broadcasts-on-level."+ level, Bukkit.getOfflinePlayer(id)).replace("%player%", Bukkit.getOfflinePlayer(id).getName()));
        }

        for(String str : config.getStringList("commands-on-level."+ level)){
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), PlaceholderAPI.setPlaceholders(Bukkit.getOfflinePlayer(id), str.replace("%player%", Bukkit.getOfflinePlayer(id).getName())));
        }

        //message

        if(Bukkit.getPlayer(id) != null){

            Bukkit.getPlayer(id).sendMessage(PlayerLeveling.getMessage("message-to-player-level-up", Bukkit.getOfflinePlayer(id)));

        }

    }


}
