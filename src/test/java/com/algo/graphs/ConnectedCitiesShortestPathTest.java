package com.algo.graphs;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

public class ConnectedCitiesShortestPathTest {

    @Test
    void testDijkstra() {
        int n = 5;

        List<List<ConnectedCitiesShortestPath.Edge>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());

        // Undirected weighted graph
        graph.get(0).add(new ConnectedCitiesShortestPath.Edge(1, 2));
        graph.get(1).add(new ConnectedCitiesShortestPath.Edge(0, 2));

        graph.get(1).add(new ConnectedCitiesShortestPath.Edge(2, 4));
        graph.get(2).add(new ConnectedCitiesShortestPath.Edge(1, 4));

        graph.get(0).add(new ConnectedCitiesShortestPath.Edge(3, 1));
        graph.get(3).add(new ConnectedCitiesShortestPath.Edge(0, 1));

        graph.get(3).add(new ConnectedCitiesShortestPath.Edge(4, 7));
        graph.get(4).add(new ConnectedCitiesShortestPath.Edge(3, 7));

        graph.get(2).add(new ConnectedCitiesShortestPath.Edge(4, 1));
        graph.get(4).add(new ConnectedCitiesShortestPath.Edge(2, 1));

        var dijkstra = new ConnectedCitiesShortestPath();
        int[] dist = dijkstra.dijkstra(n, graph, 0);

        assertArrayEquals(
            new int[]{0, 2, 6, 1, 7},
            dist
        );
    }
}
