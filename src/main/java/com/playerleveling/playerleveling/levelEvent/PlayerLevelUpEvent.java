package com.playerleveling.playerleveling.levelEvent;

import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public class PlayerLevelUpEvent extends Event {


    //Extern spigot event when a player levels up

    private static final HandlerList HANDLERS = new HandlerList();
    private final UUID id;
    private final int level;

    /**
     *Id is the UUID of the player that levelled up, doesn't have to be online on the server, level is the level he levelled up to. Will also be called if the player has had a higher level, but still levelled up.
     */
    public PlayerLevelUpEvent(UUID id, int level){

        this.id = id;
        this.level = level;

    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }


    public UUID getId() {
        return id;
    }

    public int getLevel() {
        return level;
    }
}
