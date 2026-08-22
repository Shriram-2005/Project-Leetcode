package graphs;

import java.util.*;

/**
 * 2. CLONE GRAPH
 */
public class CloneGraph {

    // BASIC: BFS building clone map, two passes (create nodes, then link neighbors) -> O(V+E) time, O(V) space
    public Node cloneGraphBasic(Node node) {
        if (node == null) return null;
        Map<Node, Node> clones = new HashMap<>();
        Queue<Node> queue = new LinkedList<>();
        queue.offer(node);
        clones.put(node, new Node(node.val));
        // pass 1: discover all nodes and create clones (no neighbor linking yet)
        while (!queue.isEmpty()) {
            Node curr = queue.poll();
            for (Node neighbor : curr.neighbors) {
                if (!clones.containsKey(neighbor)) {
                    clones.put(neighbor, new Node(neighbor.val));
                    queue.offer(neighbor);
                }
            }
        }
        // pass 2: link neighbors on the clones
        for (Node original : clones.keySet()) {
            for (Node neighbor : original.neighbors) {
                clones.get(original).neighbors.add(clones.get(neighbor));
            }
        }
        return clones.get(node);
    }

    // ADVANCED: recursive DFS, linking neighbors as they're discovered (single pass) -> O(V+E) time, O(V) space
    public Node cloneGraphAdvanced(Node node) {
        return dfsClone(node, new HashMap<>());
    }
    
    private Node dfsClone(Node node, Map<Node, Node> clones) {
        if (node == null) return null;
        if (clones.containsKey(node)) return clones.get(node);
        Node clone = new Node(node.val);
        clones.put(node, clone);
        for (Node neighbor : node.neighbors) {
            clone.neighbors.add(dfsClone(neighbor, clones));
        }
        return clone;
    }

    // OPTIMAL: iterative BFS combining creation and linking in a single pass -> O(V+E) time, O(V) space, no recursion overhead
    public Node cloneGraphOptimal(Node node) {
        if (node == null) return null;
        Map<Node, Node> clones = new HashMap<>();
        clones.put(node, new Node(node.val));
        Queue<Node> queue = new LinkedList<>();
        queue.offer(node);

        while (!queue.isEmpty()) {
            Node curr = queue.poll();
            Node currClone = clones.get(curr);
            for (Node neighbor : curr.neighbors) {
                if (!clones.containsKey(neighbor)) {
                    clones.put(neighbor, new Node(neighbor.val));
                    queue.offer(neighbor);
                }
                currClone.neighbors.add(clones.get(neighbor)); // link immediately, no second pass needed
            }
        }
        return clones.get(node);
    }
}
