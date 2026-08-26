package com.disasterrescue.disasterrescuenavigationsystem.algorithm;

import com.disasterrescue.disasterrescuenavigationsystem.model.Graph;
import com.disasterrescue.disasterrescuenavigationsystem.model.Location;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import com.disasterrescue.disasterrescuenavigationsystem.model.Road;
public class BellmanFordAlgorithm {

    public List<Location> findShortestPath(
            Graph graph,
            Location source,
            Location destination) {
        Map<Location, Double> distances = new HashMap<>();
        Map<Location, Location> previous = new HashMap<>();
        for (Location location : graph.getLocations()) {
            distances.put(location, Double.POSITIVE_INFINITY);
        }

        distances.put(source, 0.0);
        for (int i = 0; i < graph.getLocations().size() - 1; i++) {

            for (Road road : graph.getRoads()) {

                if (road.isBlocked()) {
                    continue;
                }

                Location sourceLocation = road.getSource();
                Location destinationLocation = road.getDestination();

                if (distances.get(sourceLocation) == Double.POSITIVE_INFINITY) {
                    continue;
                }

                double newDistance =
                        distances.get(sourceLocation) + road.getDistance();

                if (newDistance < distances.get(destinationLocation)) {
                    distances.put(destinationLocation, newDistance);
                    previous.put(destinationLocation, sourceLocation);
                }
            }
        }
        if (distances.get(destination) == Double.POSITIVE_INFINITY) {
            return new ArrayList<>();
        }
        List<Location> path = new ArrayList<>();

        Location current = destination;

        while (current != null) {

            path.add(current);

            if (current.equals(source)) {
                break;
            }

            current = previous.get(current);
        }

        Collections.reverse(path);

        if (!path.isEmpty() && !path.get(0).equals(source)) {
            return new ArrayList<>();
        }

        return path;

    }
}