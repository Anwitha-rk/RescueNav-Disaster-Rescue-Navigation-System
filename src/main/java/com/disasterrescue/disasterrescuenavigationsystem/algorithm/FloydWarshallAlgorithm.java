package com.disasterrescue.disasterrescuenavigationsystem.algorithm;

import com.disasterrescue.disasterrescuenavigationsystem.model.Graph;
import com.disasterrescue.disasterrescuenavigationsystem.model.Location;
import com.disasterrescue.disasterrescuenavigationsystem.model.Road;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
public class FloydWarshallAlgorithm {

    public List<Location> findShortestPath(
            Graph graph,
            Location source,
            Location destination) {

        Map<Location, Map<Location, Double>> distances = new HashMap<>();
        Map<Location, Map<Location, Location>> next = new HashMap<>();

        for (Location from : graph.getLocations()) {

            Map<Location, Double> row = new HashMap<>();

            for (Location to : graph.getLocations()) {

                if (from.equals(to)) {
                    row.put(to, 0.0);
                } else {
                    row.put(to, Double.POSITIVE_INFINITY);
                }
            }

            distances.put(from, row);
            Map<Location, Location> nextRow = new HashMap<>();

            for (Location to : graph.getLocations()) {
                nextRow.put(to, null);
            }

            next.put(from, nextRow);
        }
        for (Road road : graph.getRoads()) {

            if (road.isBlocked()) {
                continue;
            }

            Location from = road.getSource();
            Location to = road.getDestination();

            distances.get(from).put(to, road.getDistance());
            next.get(from).put(to, to);
        }
        for (Location intermediate : graph.getLocations()) {

            for (Location from : graph.getLocations()) {

                for (Location to : graph.getLocations()) {

                    double throughIntermediate =
                            distances.get(from).get(intermediate)
                                    + distances.get(intermediate).get(to);

                    if (throughIntermediate < distances.get(from).get(to)) {
                        distances.get(from).put(to, throughIntermediate);
                        next.get(from).put(to, next.get(from).get(intermediate));
                    }
                }
            }
        }
        if (next.get(source).get(destination) == null) {
            return new ArrayList<>();
        }

        List<Location> path = new ArrayList<>();

        Location current = source;
        path.add(current);

        while (!current.equals(destination)) {

            current = next.get(current).get(destination);

            if (current == null) {
                return new ArrayList<>();
            }

            path.add(current);
        }

        return path;
    }
}