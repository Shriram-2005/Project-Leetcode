package trees;

import java.util.*;

/**
 * 3. LOWEST COMMON ANCESTOR (of a Binary Tree, not necessarily BST)
 */
public class LowestCommonAncestor {

    // BASIC: find full root-to-node path for both p and q, compare paths -> O(n) time, O(n) space
    public TreeNode lowestCommonAncestorBasic(TreeNode root, TreeNode p, TreeNode q) {
        List<TreeNode> pathP = new ArrayList<>();
        List<TreeNode> pathQ = new ArrayList<>();
        findPath(root, p, new ArrayList<>(), pathP);
        findPath(root, q, new ArrayList<>(), pathQ);

        TreeNode lca = null;
        int minLen = Math.min(pathP.size(), pathQ.size());
        for (int i = 0; i < minLen; i++) {
            if (pathP.get(i) == pathQ.get(i)) lca = pathP.get(i);
            else break;
        }
        return lca;
    }
    
    private boolean findPath(TreeNode node, TreeNode target, List<TreeNode> path, List<TreeNode> result) {
        if (node == null) return false;
        path.add(node);
        if (node == target) {
            result.addAll(path);
            return true;
        }
        if (findPath(node.left, target, path, result) || findPath(node.right, target, path, result)) {
            return true;
        }
        path.remove(path.size() - 1);
        return false;
    }

    // ADVANCED: store parent pointers via map, then walk ancestors of p into a set, walk q up until match -> O(n) time, O(n) space
    public TreeNode lowestCommonAncestorAdvanced(TreeNode root, TreeNode p, TreeNode q) {
        Map<TreeNode, TreeNode> parent = new HashMap<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        parent.put(root, null);
        while (!parent.containsKey(p) || !parent.containsKey(q)) {
            TreeNode node = stack.pop();
            if (node.left != null) { parent.put(node.left, node); stack.push(node.left); }
            if (node.right != null) { parent.put(node.right, node); stack.push(node.right); }
        }
        Set<TreeNode> ancestorsOfP = new HashSet<>();
        for (TreeNode curr = p; curr != null; curr = parent.get(curr)) ancestorsOfP.add(curr);
        TreeNode curr = q;
        while (!ancestorsOfP.contains(curr)) curr = parent.get(curr);
        return curr;
    }

    // OPTIMAL: single recursive pass, return node itself when p or q found, bubble up -> O(n) time, O(h) space
    public TreeNode lowestCommonAncestorOptimal(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) return root;
        TreeNode left = lowestCommonAncestorOptimal(root.left, p, q);
        TreeNode right = lowestCommonAncestorOptimal(root.right, p, q);
        if (left != null && right != null) return root; // p and q found in different subtrees -> root is LCA
        return (left != null) ? left : right; // both in same subtree, or one/none found
    }
}
