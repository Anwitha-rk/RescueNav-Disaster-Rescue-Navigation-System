package com.disasterrescue.disasterrescuenavigationsystem.model;

import java.util.List;

public class RouteResponse {

    private String source;
    private String destination;
    private String algorithm;
    private List<String> route;
    private String message;

    public RouteResponse(
            String source,
            String destination,
            String algorithm,
            List<String> route,
            String message) {

        this.source = source;
        this.destination = destination;
        this.algorithm = algorithm;
        this.route = route;
        this.message = message;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public String getAlgorithm() {
        return algorithm;
    }

    public List<String> getRoute() {
        return route;
    }

    public String getMessage() {
        return message;
    }
}