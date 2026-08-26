package com.disasterrescue.disasterrescuenavigationsystem.service;

import com.disasterrescue.disasterrescuenavigationsystem.algorithm.BellmanFordAlgorithm;
import com.disasterrescue.disasterrescuenavigationsystem.algorithm.DijkstraAlgorithm;
import com.disasterrescue.disasterrescuenavigationsystem.algorithm.FloydWarshallAlgorithm;
import com.disasterrescue.disasterrescuenavigationsystem.model.Graph;
import com.disasterrescue.disasterrescuenavigationsystem.model.Location;

import java.util.ArrayList;
import java.util.List;

public class RouteService {

    private DijkstraAlgorithm dijkstraAlgorithm;
    private BellmanFordAlgorithm bellmanFordAlgorithm;
    private FloydWarshallAlgorithm floydWarshallAlgorithm;

    public RouteService() {
        dijkstraAlgorithm = new DijkstraAlgorithm();
        bellmanFordAlgorithm = new BellmanFordAlgorithm();
        floydWarshallAlgorithm = new FloydWarshallAlgorithm();
    }

    public List<Location> calculateRoute(
            Graph graph,
            Location source,
            Location destination,
            String algorithm) {

        if (algorithm.equalsIgnoreCase("dijkstra")) {
            return dijkstraAlgorithm.findShortestPath(
                    graph, source, destination);
        }

        if (algorithm.equalsIgnoreCase("bellman-ford")) {
            return bellmanFordAlgorithm.findShortestPath(
                    graph, source, destination);
        }

        if (algorithm.equalsIgnoreCase("floyd-warshall")) {
            return floydWarshallAlgorithm.findShortestPath(
                    graph, source, destination);
        }

        return new ArrayList<>();
    }
}