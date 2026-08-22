package graphs;

import java.util.*;

/**
 * 4. COURSE SCHEDULE - can all courses be finished given prerequisites? (cycle detection)
 */
public class CourseSchedule {

    // BASIC: repeatedly remove courses with no remaining prerequisites, if none left to remove but courses remain -> cycle
    public boolean canFinishBasic(int numCourses, int[][] prerequisites) {
        int[] inDegree = new int[numCourses];
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) graph.add(new ArrayList<>());
        for (int[] p : prerequisites) {
            graph.get(p[1]).add(p[0]);
            inDegree[p[0]]++;
        }

        boolean[] removed = new boolean[numCourses];
        int removedCount = 0;
        for (int iter = 0; iter < numCourses; iter++) {
            boolean foundRemovable = false;
            for (int course = 0; course < numCourses; course++) {
                if (!removed[course] && inDegree[course] == 0) {
                    removed[course] = true;
                    removedCount++;
                    foundRemovable = true;
                    for (int next : graph.get(course)) inDegree[next]--;
                }
            }
            if (!foundRemovable) break; // no progress this round means remaining courses form a cycle
        }
        return removedCount == numCourses;
    }

    // ADVANCED: DFS cycle detection with a 3-state coloring (unvisited/visiting/visited) -> O(V+E) time
    public boolean canFinishAdvanced(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) graph.add(new ArrayList<>());
        for (int[] p : prerequisites) graph.get(p[1]).add(p[0]);

        int[] state = new int[numCourses]; // 0 = unvisited, 1 = visiting (in current DFS path), 2 = fully visited
        for (int i = 0; i < numCourses; i++) {
            if (state[i] == 0 && hasCycle(graph, i, state)) return false;
        }
        return true;
    }
    
    private boolean hasCycle(List<List<Integer>> graph, int node, int[] state) {
        state[node] = 1; // mark as currently being visited (in the recursion stack)
        for (int next : graph.get(node)) {
            if (state[next] == 1) return true; // back edge to a node in the current path -> cycle
            if (state[next] == 0 && hasCycle(graph, next, state)) return true;
        }
        state[node] = 2; // done exploring this node, safe
        return false;
    }

    // OPTIMAL: Kahn's algorithm (BFS topological sort) using a queue of zero-in-degree nodes -> O(V+E) time, iterative (no recursion)
    public boolean canFinishOptimal(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        int[] inDegree = new int[numCourses];
        for (int i = 0; i < numCourses; i++) graph.add(new ArrayList<>());
        for (int[] p : prerequisites) {
            graph.get(p[1]).add(p[0]);
            inDegree[p[0]]++;
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) queue.offer(i); // courses with no prerequisites can start immediately
        }

        int completed = 0;
        while (!queue.isEmpty()) {
            int course = queue.poll();
            completed++;
            for (int next : graph.get(course)) {
                inDegree[next]--;
                if (inDegree[next] == 0) queue.offer(next);
            }
        }
        return completed == numCourses; // if not all completed, a cycle blocked some courses
    }
}
