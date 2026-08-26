package com.disasterrescue.disasterrescuenavigationsystem.controller;

import com.disasterrescue.disasterrescuenavigationsystem.model.Graph;
import com.disasterrescue.disasterrescuenavigationsystem.model.Location;
import com.disasterrescue.disasterrescuenavigationsystem.model.Road;
import com.disasterrescue.disasterrescuenavigationsystem.model.RouteResponse;
import com.disasterrescue.disasterrescuenavigationsystem.service.RouteService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class RouteController {

    private final RouteService routeService;
    private final Graph graph;

    public RouteController() {

        routeService = new RouteService();
        graph = new Graph();

        // =========================
        // LOCATIONS
        // =========================

        Location hospital =
                new Location(1, "Hospital");

        Location policeStation =
                new Location(2, "Police Station");

        Location fireStation =
                new Location(3, "Fire Station");

        Location reliefCamp =
                new Location(4, "Relief Camp");

        Location cityCenter =
                new Location(5, "City Center");

        Location busStand =
                new Location(6, "Bus Stand");


        // =========================
        // ADD LOCATIONS
        // =========================

        graph.addLocation(hospital);
        graph.addLocation(policeStation);
        graph.addLocation(fireStation);
        graph.addLocation(reliefCamp);
        graph.addLocation(cityCenter);
        graph.addLocation(busStand);


        // =========================
        // ADD ROADS
        // =========================

        graph.addRoad(
                new Road(hospital, cityCenter, 5)
        );

        graph.addRoad(
                new Road(hospital, policeStation, 3)
        );

        graph.addRoad(
                new Road(policeStation, fireStation, 4)
        );

        graph.addRoad(
                new Road(policeStation, cityCenter, 2)
        );

        graph.addRoad(
                new Road(fireStation, reliefCamp, 3)
        );

        graph.addRoad(
                new Road(cityCenter, reliefCamp, 4)
        );

        graph.addRoad(
                new Road(cityCenter, busStand, 2)
        );

        graph.addRoad(
                new Road(busStand, reliefCamp, 3)
        );
    }


    // =====================================================
    // CALCULATE SAFE ROUTE
    // =====================================================

    @GetMapping("/api/route")
    public RouteResponse calculateRoute(

            @RequestParam int source,

            @RequestParam int destination,

            @RequestParam(
                    defaultValue = "dijkstra"
            )
            String algorithm,

            @RequestParam(
                    required = false
            )
            List<String> blockedRoads
    ) {

        // =========================
        // FIND LOCATIONS
        // =========================

        Location sourceLocation =
                findLocation(source);

        Location destinationLocation =
                findLocation(destination);


        // =========================
        // VALIDATION
        // =========================

        if (
                sourceLocation == null ||
                        destinationLocation == null
        ) {

            return new RouteResponse(

                    "Unknown",

                    "Unknown",

                    algorithm,

                    List.of(),

                    "Invalid source or destination"
            );
        }


        // =================================================
        // RESET ALL ROADS
        // =================================================

        for (Road road : graph.getRoads()) {

            road.setBlocked(false);
        }


        // =================================================
        // BLOCK ROADS RECEIVED FROM FRONTEND
        // =================================================

        if (
                blockedRoads != null &&
                        !blockedRoads.isEmpty()
        ) {

            for (
                    String blockedRoad :
                    blockedRoads
            ) {

                if (
                        blockedRoad == null ||
                                blockedRoad.isBlank()
                ) {
                    continue;
                }


                String[] parts =
                        blockedRoad.split("-");


                if (parts.length != 2) {
                    continue;
                }


                try {

                    int blockedSource =
                            Integer.parseInt(parts[0]);

                    int blockedDestination =
                            Integer.parseInt(parts[1]);


                    // ==========================================
                    // CHECK EVERY ROAD
                    // ==========================================

                    for (
                            Road road :
                            graph.getRoads()
                    ) {

                        int roadSource =
                                road.getSource().getId();

                        int roadDestination =
                                road.getDestination().getId();


                        // ==========================================
                        // BLOCK BOTH DIRECTIONS
                        // ==========================================

                        boolean sameDirection =
                                roadSource ==
                                        blockedSource
                                        &&
                                        roadDestination ==
                                                blockedDestination;


                        boolean reverseDirection =
                                roadSource ==
                                        blockedDestination
                                        &&
                                        roadDestination ==
                                                blockedSource;


                        if (
                                sameDirection ||
                                        reverseDirection
                        ) {

                            road.setBlocked(true);
                        }
                    }

                }
                catch (
                        NumberFormatException e
                ) {

                    System.out.println(
                            "Invalid blocked road: "
                                    + blockedRoad
                    );
                }
            }
        }


        // =================================================
        // CALCULATE ROUTE
        // =================================================

        List<Location> locations =
                routeService.calculateRoute(

                        graph,

                        sourceLocation,

                        destinationLocation,

                        algorithm
                );


        // =================================================
        // CONVERT LOCATIONS TO NAMES
        // =================================================

        List<String> routeNames =
                locations.stream()
                        .map(Location::getName)
                        .toList();


        // =================================================
        // NO ROUTE
        // =================================================

        if (routeNames.isEmpty()) {

            return new RouteResponse(

                    sourceLocation.getName(),

                    destinationLocation.getName(),

                    algorithm,

                    routeNames,

                    "No safe route available because the current roads are blocked."
            );
        }


        // =================================================
        // SUCCESS
        // =================================================

        return new RouteResponse(

                sourceLocation.getName(),

                destinationLocation.getName(),

                algorithm,

                routeNames,

                "Safe route found avoiding blocked roads."
        );
    }


    // =====================================================
    // FIND LOCATION BY ID
    // =====================================================

    private Location findLocation(int id) {

        for (
                Location location :
                graph.getLocations()
        ) {

            if (
                    location.getId() == id
            ) {

                return location;
            }
        }

        return null;
    }
}