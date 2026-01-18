package com.playerleveling.playerleveling.LevelCommand;

import com.playerleveling.playerleveling.PlayerLeveling;
import com.playerleveling.playerleveling.api.PlayerLevelingAPI;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.util.StringUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class PlayerLeveladminCommand implements CommandExecutor, TabCompleter {


    //leveladmin addexp
    //leveladmin takeexp
    //leveladmin setexp

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {

        OfflinePlayer player = Bukkit.getOfflinePlayer(args[1]);

        if(!sender.isOp()) return false;

        if(args.length != 3){
            //not correct amount of args
            sender.sendMessage(PlayerLeveling.getMessage("incorrect-leveladmin-args", player));
            return false;
        }

        if(!player.hasPlayedBefore()){
            //message no player  found
            sender.sendMessage(PlayerLeveling.getMessage("player-not-found-leveladmin", player));
            return false;
        }

        try {
            int exp = Integer.parseInt(args[2]);

            if(args[0].equalsIgnoreCase("addexp")){
                PlayerLeveling.getInstance().getApiInstance().addExp(player.getUniqueId(), exp);

                //message worked
                sender.sendMessage(PlayerLeveling.getMessage("command-worked-leveladmin", player));
            }else if(args[0].equalsIgnoreCase("takeexp")){
                PlayerLeveling.getInstance().getApiInstance().takeExp(player.getUniqueId(), exp);

                //message worked
                sender.sendMessage(PlayerLeveling.getMessage("command-worked-leveladmin", player));
            }else if(args[0].equalsIgnoreCase("setexp")){
                PlayerLeveling.getInstance().getApiInstance().setExp(player.getUniqueId(), exp);

                //message worked
                sender.sendMessage(PlayerLeveling.getMessage("command-worked-leveladmin", player));
            }else{
                //Invalid command arg
                sender.sendMessage(PlayerLeveling.getMessage("incorrect-leveladmin-args", player));
            }

        }catch(NumberFormatException x){
            //message
            sender.sendMessage(PlayerLeveling.getMessage("number-format-exception-leveladmin", player));
            return false;
        }

        return false;
    }


    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if(args.length == 1 && sender.isOp()){
            return StringUtil.copyPartialMatches(args[0], Arrays.asList("addexp","takeexp", "setexp"), new ArrayList<>());
        }else if(args.length == 3 && sender.isOp()){
            return StringUtil.copyPartialMatches(args[2], Collections.singletonList("<Number>"), new ArrayList<>());
        }

        return null;
    }
}
