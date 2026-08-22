package trees;

import java.util.*;

/**
 * 1. BINARY TREE LEVEL ORDER TRAVERSAL
 */
public class BinaryTreeLevelOrderTraversal {

    // BASIC: recursive DFS while tracking depth, append to list-of-lists by depth index -> O(n) time, O(n) space
    public List<List<Integer>> levelOrderBasic(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        dfsLevels(root, 0, result);
        return result;
    }
    
    private void dfsLevels(TreeNode node, int depth, List<List<Integer>> result) {
        if (node == null) return;
        if (result.size() == depth) result.add(new ArrayList<>());
        result.get(depth).add(node.val);
        dfsLevels(node.left, depth + 1, result);
        dfsLevels(node.right, depth + 1, result);
    }

    // ADVANCED: BFS using a queue, processing one node at a time without tracking level boundaries explicitly
    public List<List<Integer>> levelOrderAdvanced(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;
        Queue<TreeNode> queue = new LinkedList<>();
        Queue<Integer> depths = new LinkedList<>();
        queue.offer(root);
        depths.offer(0);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            int depth = depths.poll();
            if (result.size() == depth) result.add(new ArrayList<>());
            result.get(depth).add(node.val);
            if (node.left != null) { queue.offer(node.left); depths.offer(depth + 1); }
            if (node.right != null) { queue.offer(node.right); depths.offer(depth + 1); }
        }
        return result;
    }

    // OPTIMAL: BFS processing entire level at once using queue size snapshot -> O(n) time, O(n) space, cleanest form
    public List<List<Integer>> levelOrderOptimal(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size(); // snapshot: exactly how many nodes are in this level
            List<Integer> currentLevel = new ArrayList<>();
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                currentLevel.add(node.val);
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            result.add(currentLevel);
        }
        return result;
    }
}
