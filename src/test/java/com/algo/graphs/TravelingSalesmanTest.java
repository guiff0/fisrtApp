package com.algo.graphs;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TravelingSalesmanTest {

    @Test
    void testTSP() {
        int[][] dist = {
            {0, 10, 15, 20},
            {10, 0, 35, 25},
            {15, 35, 0, 30},
            {20, 25, 30, 0}
        };

        var tsp = new TravelingSalesman();
        int result = tsp.tsp(dist);

        // Known optimal tour cost = 80
        assertEquals(80, result);
    }
}
