package graphs;

import java.util.*;

public class Node {
    public int val;
    public List<Node> neighbors;
    
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    
    public Node(int val) {
        this.val = val;
        this.neighbors = new ArrayList<Node>();
    }
    
    public Node(int val, ArrayList<Node> neighbors) {
        this.val = val;
        this.neighbors = neighbors;
    }
}
