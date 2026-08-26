# RescueNav – Disaster Rescue Navigation System

RescueNav is a disaster rescue navigation system developed using Java and Spring Boot. It helps emergency teams find safe routes between important locations while considering blocked roads caused by disasters.

## Features

- Emergency network map with important locations
- Detection and display of blocked roads
- Safe route calculation
- Alternative route calculation when roads are blocked
- Multiple route-finding algorithms
- Emergency incident monitoring
- Incident history
- Real-time route updates

## Locations

The system contains six locations:

- Hospital
- Police Station
- Fire Station
- Relief Camp
- City Center
- Bus Stand

## Algorithms Used

### Dijkstra's Algorithm
Used to find the shortest safe route when all road weights are non-negative.

### Bellman-Ford Algorithm
Used as an alternative shortest-path algorithm.

### Floyd-Warshall Algorithm
Used for finding shortest paths between locations in the network.

## Technologies Used

- Java
- Spring Boot
- HTML
- CSS
- JavaScript
- Graph Algorithms
- Maven

## How It Works

1. The emergency network contains locations connected by roads.
2. Each road has a distance/weight.
3. When a road becomes blocked, it is marked as unavailable.
4. The selected algorithm ignores blocked roads.
5. The system calculates an alternative safe route.
6. The recommended route is displayed on the emergency map.

## Project Structure

```text
src/
 └── main/
     ├── java/
     │   └── com.disasterrescue.disasterrescuenavigationsystem/
     │       ├── algorithm/
     │       ├── controller/
     │       ├── model/
     │       └── service/
     │
     └── resources/
         └── static/
             └── index.html

pom.xml
README.md