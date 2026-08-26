package com.disasterrescue.disasterrescuenavigationsystem.model;

import java.util.ArrayList;
import java.util.List;

public class Graph {

    private List<Location> locations;
    private List<Road> roads;

    public Graph() {
        locations = new ArrayList<>();
        roads = new ArrayList<>();
    }

    public void addLocation(Location location) {
        locations.add(location);
    }

    public void addRoad(Road road) {
        roads.add(road);
    }

    public List<Location> getLocations() {
        return locations;
    }

    public List<Road> getRoads() {
        return roads;
    }
}