package com.disasterrescue.disasterrescuenavigationsystem.service;

import com.disasterrescue.disasterrescuenavigationsystem.model.Graph;
import com.disasterrescue.disasterrescuenavigationsystem.model.Location;
import com.disasterrescue.disasterrescuenavigationsystem.model.Road;

public class GraphService {

    private Graph graph;

    public GraphService() {
        graph = new Graph();
    }

    public void addLocation(Location location) {
        graph.addLocation(location);
    }

    public void addRoad(Road road) {
        graph.addRoad(road);
    }

    public Graph getGraph() {
        return graph;
    }
    public void setRoadBlocked(Road road, boolean blocked) {
        road.setBlocked(blocked);
    }
}