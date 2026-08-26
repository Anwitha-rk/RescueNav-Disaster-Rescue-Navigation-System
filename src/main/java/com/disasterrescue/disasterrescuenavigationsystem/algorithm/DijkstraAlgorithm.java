package com.disasterrescue.disasterrescuenavigationsystem.algorithm;

import com.disasterrescue.disasterrescuenavigationsystem.model.Graph;
import com.disasterrescue.disasterrescuenavigationsystem.model.Location;
import com.disasterrescue.disasterrescuenavigationsystem.model.Road;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class DijkstraAlgorithm {

    public List<Location> findShortestPath(
            Graph graph,
            Location source,
            Location destination) {

        Map<Location, Double> distances = new HashMap<>();
        Map<Location, Location> previous = new HashMap<>();

        // Initially, every location is unreachable
        for (Location location : graph.getLocations()) {
            distances.put(location, Double.POSITIVE_INFINITY);
        }

        // Distance from source to itself is 0
        distances.put(source, 0.0);

        Set<Location> visited = new HashSet<>();

        while (true) {

            // Find the unvisited location with the smallest distance
            Location current = null;
            double smallestDistance = Double.POSITIVE_INFINITY;

            for (Location location : graph.getLocations()) {

                if (!visited.contains(location)
                        && distances.get(location) < smallestDistance) {

                    smallestDistance = distances.get(location);
                    current = location;
                }
            }

            // No reachable location remains
            if (current == null) {
                break;
            }

            visited.add(current);

            // Destination reached
            if (current.equals(destination)) {
                break;
            }

            // Check roads connected to current location
            for (Road road : graph.getRoads()) {

                // Ignore blocked roads
                if (road.isBlocked()) {
                    continue;
                }

                // Only consider roads starting from current location
                if (!road.getSource().equals(current)) {
                    continue;
                }

                Location neighbor = road.getDestination();

                double newDistance =
                        distances.get(current) + road.getDistance();

                // Found a shorter route
                if (newDistance < distances.get(neighbor)) {

                    distances.put(neighbor, newDistance);

                    // Remember where we came from
                    previous.put(neighbor, current);
                }
            }
        }

        // Build the route
        List<Location> path = new ArrayList<>();

        Location current = destination;

        while (current != null) {

            path.add(current);

            if (current.equals(source)) {
                break;
            }

            current = previous.get(current);
        }

        // Reverse the route so it starts from the source
        Collections.reverse(path);

        // If the destination was never reached
        if (!path.isEmpty() && !path.get(0).equals(source)) {
            return new ArrayList<>();
        }

        return path;
    }
}