package advanced_graphs;

import java.util.*;

/**
 * 3. CHEAPEST FLIGHTS WITHIN K STOPS
 */
public class CheapestFlightsWithinKStops {

    // BASIC: DFS trying all paths within k stops, tracking min cost -> exponential time, very slow
    public int findCheapestPriceBasic(int n, int[][] flights, int src, int dst, int k) {
        @SuppressWarnings("unchecked")
        List<int[]>[] graph = new List[n];
        for (int i = 0; i < n; i++) graph[i] = new ArrayList<>();
        for (int[] f : flights) graph[f[0]].add(new int[]{f[1], f[2]});

        int[] best = {Integer.MAX_VALUE};
        dfsCheapest(graph, src, dst, k + 1, 0, best);
        return best[0] == Integer.MAX_VALUE ? -1 : best[0];
    }
    
    private void dfsCheapest(List<int[]>[] graph, int curr, int dst, int stopsLeft, int cost, int[] best) {
        if (curr == dst) { best[0] = Math.min(best[0], cost); return; }
        if (stopsLeft == 0) return;
        for (int[] edge : graph[curr]) {
            if (cost + edge[1] < best[0]) { // basic pruning
                dfsCheapest(graph, edge[0], dst, stopsLeft - 1, cost + edge[1], best);
            }
        }
    }

    // ADVANCED: Bellman-Ford limited to k+1 iterations (relax edges layer by layer) -> O(k*E) time
    public int findCheapestPriceAdvanced(int n, int[][] flights, int src, int dst, int k) {
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        for (int i = 0; i <= k; i++) {
            int[] temp = dist.clone(); // must use a snapshot so we only use edges from the PREVIOUS layer
            for (int[] f : flights) {
                int u = f[0], v = f[1], w = f[2];
                if (dist[u] != Integer.MAX_VALUE && dist[u] + w < temp[v]) {
                    temp[v] = dist[u] + w;
                }
            }
            dist = temp;
        }
        return dist[dst] == Integer.MAX_VALUE ? -1 : dist[dst];
    }

    // OPTIMAL: same Bellman-Ford idea, but iterate only over relevant edges to avoid extra work -> O(k*E) time, cleanest form
    public int findCheapestPriceOptimal(int n, int[][] flights, int src, int dst, int k) {
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        for (int i = 0; i <= k; i++) {
            int[] newDist = dist.clone();
            boolean updated = false;
            for (int[] f : flights) {
                int u = f[0], v = f[1], w = f[2];
                if (dist[u] != Integer.MAX_VALUE && dist[u] + w < newDist[v]) {
                    newDist[v] = dist[u] + w;
                    updated = true;
                }
            }
            dist = newDist;
            if (!updated) break; // early exit: no improvements this round, further rounds won't help
        }
        return dist[dst] == Integer.MAX_VALUE ? -1 : dist[dst];
    }
}
