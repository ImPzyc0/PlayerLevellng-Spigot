package com.playerleveling.playerleveling;

import com.playerleveling.playerleveling.api.PlayerLevelingAPI;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class PlayerLevellingPlaceholders extends PlaceholderExpansion {


    @Override
    public @NotNull String getIdentifier() {
        return "playerlevelling";
    }

    @Override
    public @NotNull String getAuthor() {
        return "Pzyc0/Daniel Baur";
    }

    @Override
    public @NotNull String getVersion() {
        return "1.0";
    }

    @Override
    public @Nullable String onRequest(OfflinePlayer player, @NotNull String params) {

        // all numbers have 1 number after the decimal point

        if(params.equalsIgnoreCase("actualexp")){
            return String.valueOf(Math.round(PlayerLeveling.getInstance().getApiInstance().getActualLevelExp(player.getUniqueId())));
        }else if(params.equalsIgnoreCase("neededexp")){
            return String.valueOf(Math.round(PlayerLeveling.getInstance().getApiInstance().getActualLevelExp(player.getUniqueId())+PlayerLeveling.getInstance().getApiInstance().getRemainingExp(player.getUniqueId())));
        }else if(params.equalsIgnoreCase("level")){
            return String.valueOf(PlayerLeveling.getInstance().getApiInstance().getLevel(player.getUniqueId()));
        }else if(params.equalsIgnoreCase("nextLevel")){
            return String.valueOf(PlayerLeveling.getInstance().getApiInstance().getNextLevel(player.getUniqueId()));
        }else if(params.equalsIgnoreCase("remainingEXP")){
            return String.valueOf(Math.round(PlayerLeveling.getInstance().getApiInstance().getRemainingExp(player.getUniqueId())));
        }

        return "";
    }

}
