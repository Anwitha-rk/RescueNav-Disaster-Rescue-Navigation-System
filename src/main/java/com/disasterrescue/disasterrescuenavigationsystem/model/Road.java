package com.disasterrescue.disasterrescuenavigationsystem.model;

public class Road {

    private Location source;
    private Location destination;
    private double distance;
    private boolean blocked;

    public Road(Location source, Location destination, double distance) {
        this.source = source;
        this.destination = destination;
        this.distance = distance;
        this.blocked = false;
    }

    public Location getSource() {
        return source;
    }

    public Location getDestination() {
        return destination;
    }

    public double getDistance() {
        return distance;
    }

    public boolean isBlocked() {
        return blocked;
    }

    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }
}