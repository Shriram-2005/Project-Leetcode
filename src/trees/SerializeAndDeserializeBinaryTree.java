package trees;

import java.util.*;

/**
 * 5. SERIALIZE AND DESERIALIZE BINARY TREE
 */
public class SerializeAndDeserializeBinaryTree {

    // BASIC: level-order serialization using indices (like a heap array), null marked as "#" -> works but wastes space for sparse trees
    public String serializeBasic(TreeNode root) {
        List<String> result = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node == null) {
                result.add("#");
            } else {
                result.add(String.valueOf(node.val));
                queue.offer(node.left);
                queue.offer(node.right);
            }
        }
        return String.join(",", result);
    }
    
    public TreeNode deserializeBasic(String data) {
        String[] values = data.split(",");
        if (values[0].equals("#")) return null;
        TreeNode root = new TreeNode(Integer.parseInt(values[0]));
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int i = 1;
        while (!queue.isEmpty() && i < values.length) {
            TreeNode node = queue.poll();
            if (!values[i].equals("#")) {
                node.left = new TreeNode(Integer.parseInt(values[i]));
                queue.offer(node.left);
            }
            i++;
            if (i < values.length && !values[i].equals("#")) {
                node.right = new TreeNode(Integer.parseInt(values[i]));
                queue.offer(node.right);
            }
            i++;
        }
        return root;
    }

    // ADVANCED: preorder DFS serialization with recursion, string-based deserialization using an index pointer
    public String serializeAdvanced(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        serializeHelper(root, sb);
        return sb.toString();
    }
    
    private void serializeHelper(TreeNode node, StringBuilder sb) {
        if (node == null) { sb.append("#,"); return; }
        sb.append(node.val).append(",");
        serializeHelper(node.left, sb);
        serializeHelper(node.right, sb);
    }
    
    public TreeNode deserializeAdvanced(String data) {
        Queue<String> tokens = new LinkedList<>(Arrays.asList(data.split(",")));
        return deserializeHelperAdvanced(tokens);
    }
    
    private TreeNode deserializeHelperAdvanced(Queue<String> tokens) {
        String val = tokens.poll();
        if (val.equals("#")) return null;
        TreeNode node = new TreeNode(Integer.parseInt(val));
        node.left = deserializeHelperAdvanced(tokens);
        node.right = deserializeHelperAdvanced(tokens);
        return node;
    }

    // OPTIMAL: preorder DFS, same asymptotic complexity as advanced but with cleaner iterator-based token consumption -> O(n) time/space
    public String serializeOptimal(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        buildString(root, sb);
        return sb.toString();
    }
    
    private void buildString(TreeNode node, StringBuilder sb) {
        if (node == null) {
            sb.append("N,"); // N marks null child
            return;
        }
        sb.append(node.val).append(",");
        buildString(node.left, sb);
        buildString(node.right, sb);
    }
    
    public TreeNode deserializeOptimal(String data) {
        Iterator<String> it = Arrays.asList(data.split(",")).iterator();
        return buildTree(it);
    }
    
    private TreeNode buildTree(Iterator<String> it) {
        String val = it.next();
        if (val.equals("N")) return null;
        TreeNode node = new TreeNode(Integer.parseInt(val));
        node.left = buildTree(it);   // preorder: left is built immediately after current
        node.right = buildTree(it);
        return node;
    }
}
