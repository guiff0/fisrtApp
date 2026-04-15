package com.algo.graphs;

public class TravelingSalesman {

    private static final int INF = 1_000_000_000;

    public int tsp(int[][] dist) {
        int n = dist.length;
        int fullMask = (1 << n) - 1;

        int[][] dp = new int[n][1 << n];

        for (int i = 0; i < n; i++)
            for (int m = 0; m < (1 << n); m++)
                dp[i][m] = INF;

        dp[0][1] = 0; // start at city 0

        for (int mask = 1; mask <= fullMask; mask++) {
            for (int u = 0; u < n; u++) {
                if ((mask & (1 << u)) == 0) continue;

                for (int v = 0; v < n; v++) {
                    if ((mask & (1 << v)) != 0) continue;

                    int nextMask = mask | (1 << v);
                    dp[v][nextMask] = Math.min(dp[v][nextMask],
                            dp[u][mask] + dist[u][v]);
                }
            }
        }

        int best = INF;
        for (int u = 1; u < n; u++) {
            best = Math.min(best, dp[u][fullMask] + dist[u][0]);
        }

        return best;
    }
}
