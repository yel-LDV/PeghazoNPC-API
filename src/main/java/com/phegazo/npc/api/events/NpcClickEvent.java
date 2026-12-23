package com.phegazo.npc.api.events;

import com.phegazo.npc.api.enums.ClickType;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import java.util.UUID;

public class NpcClickEvent extends Event implements Cancellable {
    private static final HandlerList HANDLERS = new HandlerList();

    private final Player player;
    private final ClickType clickType;
    private final String npcId;
    private final String npcName;
    private final Location npcLocation;
    private boolean cancelled;

    public NpcClickEvent(Player player, ClickType clickType, String npcId, String npcName, Location npcLocation) {
        this.player = player;
        this.clickType = clickType;
        this.npcId = npcId;
        this.npcName = npcName;
        this.npcLocation = npcLocation;
        this.cancelled = false;
    }

    public Player getPlayer() {
        return player;
    }

    public ClickType getClickType() {
        return clickType;
    }

    public String getNpcId() {
        return npcId;
    }

    public String getNpcName() {
        return npcName;
    }

    public Location getNpcLocation() {
        return npcLocation;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
