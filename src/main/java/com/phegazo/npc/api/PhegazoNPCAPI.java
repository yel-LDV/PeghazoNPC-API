package com.phegazo.npc.api;

import com.phegazo.npc.api.model.NpcInfo;
import org.bukkit.Location;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;

public interface PhegazoNPCAPI {
    NpcInfo getNPC(String id);
    List<NpcInfo> getAllNPCs();
    List<NpcInfo> getNPCsByGroup(String group);
    boolean isNPC(int entityId);
    String getVersion();
    String createNPC(String name, Location location, String skinOwner);
    boolean removeNPC(String id);
    boolean teleportNPC(String id, Location location);
    void registerClickListener(Consumer<com.phegazo.npc.api.events.NpcClickEvent> listener);
}