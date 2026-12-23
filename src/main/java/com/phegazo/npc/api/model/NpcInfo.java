package com.phegazo.npc.api.model;

import java.util.UUID;

public class NpcInfo {
    private final String id;
    private final String name;
    private final String entityType;
    private final String world;
    private final double x;
    private final double y;
    private final double z;
    private final float yaw;
    private final float pitch;
    private final String groupName;

    public NpcInfo(String id, String name, String entityType, String world, double x, double y, double z, float yaw, float pitch, String groupName) {
        this.id = id;
        this.name = name;
        this.entityType = entityType;
        this.world = world;
        this.x = x;
        this.y = y;
        this.z = z;
        this.yaw = yaw;
        this.pitch = pitch;
        this.groupName = groupName;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEntityType() {
        return entityType;
    }

    public String getWorld() {
        return world;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getZ() {
        return z;
    }

    public float getYaw() {
        return yaw;
    }

    public float getPitch() {
        return pitch;
    }

    public String getGroupName() {
        return groupName;
    }
}
