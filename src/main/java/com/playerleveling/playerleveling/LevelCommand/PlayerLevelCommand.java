package com.playerleveling.playerleveling.LevelCommand;

import com.playerleveling.playerleveling.PlayerLeveling;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;


public class PlayerLevelCommand implements CommandExecutor{
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {

        //show level command

        if(!(sender instanceof Player)) return false;
        Player player = (Player) sender;

        if(args.length == 0){

            //own level

            //Send player message from config, with own player as player

            if(PlayerLeveling.getInstance().getApiInstance().getLevel(player.getUniqueId()) != PlayerLeveling.getInstance().getApiInstance().getNextLevel(player.getUniqueId())){
                player.sendMessage(PlayerLeveling.getMessage("own-level-message", player));
            }else{
                player.sendMessage(PlayerLeveling.getMessage("own-level-maxlevel-message", player));
            }

        }else if(args.length == 1){

            //level of args[0]

            //Send player message from config, with other player as player

            if(Bukkit.getOfflinePlayer(args[0]).hasPlayedBefore()){
                OfflinePlayer otherPlayer = Bukkit.getOfflinePlayer(args[0]);
                //player found
                if(PlayerLeveling.getInstance().getApiInstance().getLevel(otherPlayer.getUniqueId()) != PlayerLeveling.getInstance().getApiInstance().getNextLevel(otherPlayer.getUniqueId())){
                    player.sendMessage((PlayerLeveling.getMessage("other-player-level-message", otherPlayer)).replace("%player%", otherPlayer.getName()));
                }else{
                    player.sendMessage((PlayerLeveling.getMessage("other-player-level-maxlevel-message", otherPlayer)).replace("%player%", otherPlayer.getName()));
                }

            }else{
                //When the player wasnt found

                player.sendMessage(PlayerLeveling.getMessage("other-player-not-found", player).replace("%player%", args[0]));

            }

        }else{
            //error message incorrect args
            player.sendMessage(PlayerLeveling.getMessage("invalid-args", player));
        }

        return false;
    }
}
