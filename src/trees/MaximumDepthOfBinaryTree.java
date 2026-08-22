package trees;

import java.util.*;

/**
 * 2. MAXIMUM DEPTH OF BINARY TREE
 */
public class MaximumDepthOfBinaryTree {

    // BASIC: BFS level counting -> O(n) time, O(n) space
    public int maxDepthBasic(TreeNode root) {
        if (root == null) return 0;
        int depth = 0;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            depth++;
        }
        return depth;
    }

    // ADVANCED: iterative DFS using an explicit stack storing (node, depth) pairs -> O(n) time, O(n) space
    public int maxDepthAdvanced(TreeNode root) {
        if (root == null) return 0;
        Deque<Object[]> stack = new ArrayDeque<>();
        stack.push(new Object[]{root, 1});
        int maxDepth = 0;
        while (!stack.isEmpty()) {
            Object[] curr = stack.pop();
            TreeNode node = (TreeNode) curr[0];
            int depth = (int) curr[1];
            maxDepth = Math.max(maxDepth, depth);
            if (node.left != null) stack.push(new Object[]{node.left, depth + 1});
            if (node.right != null) stack.push(new Object[]{node.right, depth + 1});
        }
        return maxDepth;
    }

    // OPTIMAL: simple recursive DFS -> O(n) time, O(h) space (h = height, call stack)
    public int maxDepthOptimal(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(maxDepthOptimal(root.left), maxDepthOptimal(root.right));
    }
}
