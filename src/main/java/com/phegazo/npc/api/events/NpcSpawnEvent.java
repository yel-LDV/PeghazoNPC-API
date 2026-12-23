package com.phegazo.npc.api.events;

import org.bukkit.Location;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import java.util.UUID;

public class NpcSpawnEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();

    private final String npcId;
    private final String npcName;
    private final Location location;

    public NpcSpawnEvent(String npcId, String npcName, Location location) {
        this.npcId = npcId;
        this.npcName = npcName;
        this.location = location;
    }

    public String getNpcId() {
        return npcId;
    }

    public String getNpcName() {
        return npcName;
    }

    public Location getLocation() {
        return location;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
