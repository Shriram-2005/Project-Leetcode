package advanced_graphs;

import java.util.*;

/**
 * 5. RECONSTRUCT ITINERARY - find itinerary using all tickets exactly once, in lexical order
 */
public class ReconstructItinerary {

    // BASIC: backtracking trying every permutation of ticket usage -> O(E!) time worst case
    public List<String> findItineraryBasic(List<List<String>> tickets) {
        Map<String, List<String>> graph = new HashMap<>();
        for (List<String> t : tickets) {
            graph.computeIfAbsent(t.get(0), k -> new ArrayList<>()).add(t.get(1));
        }
        for (List<String> dests : graph.values()) Collections.sort(dests);

        List<String> result = new ArrayList<>();
        result.add("JFK");
        boolean[] used = new boolean[tickets.size()];
        backtrackItinerary(graph, "JFK", tickets.size(), result, used, tickets);
        return result;
    }
    
    private boolean backtrackItinerary(Map<String, List<String>> graph, String curr, int totalTickets,
                                        List<String> result, boolean[] used, List<List<String>> tickets) {
        if (result.size() == totalTickets + 1) return true;
        List<String> destinations = graph.getOrDefault(curr, new ArrayList<>());
        for (int i = 0; i < destinations.size(); i++) {
            // find an unused ticket matching curr -> destinations.get(i)
            for (int j = 0; j < tickets.size(); j++) {
                if (!used[j] && tickets.get(j).get(0).equals(curr) && tickets.get(j).get(1).equals(destinations.get(i))) {
                    used[j] = true;
                    result.add(destinations.get(i));
                    if (backtrackItinerary(graph, destinations.get(i), totalTickets, result, used, tickets)) return true;
                    result.remove(result.size() - 1);
                    used[j] = false;
                    break;
                }
            }
        }
        return false;
    }

    // ADVANCED: backtracking using a frequency-counted adjacency map (avoids nested ticket search) -> O(E^2) time
    public List<String> findItineraryAdvanced(List<List<String>> tickets) {
        Map<String, TreeMap<String, Integer>> graph = new HashMap<>();
        for (List<String> t : tickets) {
            graph.computeIfAbsent(t.get(0), k -> new TreeMap<>())
                 .merge(t.get(1), 1, Integer::sum);
        }
        List<String> result = new ArrayList<>();
        result.add("JFK");
        backtrackFreq(graph, "JFK", tickets.size(), result);
        return result;
    }
    
    private boolean backtrackFreq(Map<String, TreeMap<String, Integer>> graph, String curr, int remaining, List<String> result) {
        if (remaining == 0) return true;
        TreeMap<String, Integer> destinations = graph.get(curr);
        if (destinations == null) return false;
        for (String next : destinations.keySet()) {
            if (destinations.get(next) > 0) {
                destinations.put(next, destinations.get(next) - 1);
                result.add(next);
                if (backtrackFreq(graph, next, remaining - 1, result)) return true;
                result.remove(result.size() - 1);
                destinations.put(next, destinations.get(next) + 1);
            }
        }
        return false;
    }

    // OPTIMAL: Hierholzer's algorithm for Eulerian path -> O(E log E) time (due to sorting), no backtracking needed
    public List<String> findItineraryOptimal(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> graph = new HashMap<>();
        for (List<String> t : tickets) {
            graph.computeIfAbsent(t.get(0), k -> new PriorityQueue<>()).offer(t.get(1));
        }
        Deque<String> path = new ArrayDeque<>();
        Deque<String> stack = new ArrayDeque<>();
        stack.push("JFK");

        while (!stack.isEmpty()) {
            String airport = stack.peek();
            PriorityQueue<String> destinations = graph.get(airport);
            if (destinations == null || destinations.isEmpty()) {
                // dead end reached, this airport is finalized in the route (Hierholzer's core trick)
                path.push(stack.pop());
            } else {
                stack.push(destinations.poll()); // always take lexicographically smallest unused destination
            }
        }
        return new ArrayList<>(path);
    }
}
