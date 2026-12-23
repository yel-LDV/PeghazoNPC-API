package com.phegazo.npc.api.events;

import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

import java.util.UUID;

public class NpcDestroyEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();

    private final String npcId;
    private final String npcName;

    public NpcDestroyEvent(String npcId, String npcName) {
        this.npcId = npcId;
        this.npcName = npcName;
    }

    public String getNpcId() {
        return npcId;
    }

    public String getNpcName() {
        return npcName;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
