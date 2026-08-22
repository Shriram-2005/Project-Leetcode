package trees;

/**
 * 4. BINARY TREE MAXIMUM PATH SUM (path can start/end anywhere, doesn't need to pass through root)
 */
public class BinaryTreeMaximumPathSum {

    // BASIC: for every node, compute the best downward path sum through it via separate helper -> O(n^2) worst case
    private int maxPathBasicResult;
    
    public int maxPathSumBasic(TreeNode root) {
        maxPathBasicResult = Integer.MIN_VALUE;
        computeAllPaths(root);
        return maxPathBasicResult;
    }
    
    private void computeAllPaths(TreeNode node) {
        if (node == null) return;
        int throughNode = maxDownwardPath(node.left) + node.val + maxDownwardPath(node.right);
        maxPathBasicResult = Math.max(maxPathBasicResult, throughNode);
        computeAllPaths(node.left);
        computeAllPaths(node.right);
    }
    
    private int maxDownwardPath(TreeNode node) {
        if (node == null) return 0;
        return Math.max(0, node.val + Math.max(maxDownwardPath(node.left), maxDownwardPath(node.right)));
    }

    // ADVANCED: single recursive pass using an array as a mutable "global max" holder -> O(n) time, O(h) space
    public int maxPathSumAdvanced(TreeNode root) {
        int[] globalMax = {Integer.MIN_VALUE};
        maxGainAdvanced(root, globalMax);
        return globalMax[0];
    }
    
    private int maxGainAdvanced(TreeNode node, int[] globalMax) {
        if (node == null) return 0;
        int leftGain = Math.max(0, maxGainAdvanced(node.left, globalMax));
        int rightGain = Math.max(0, maxGainAdvanced(node.right, globalMax));
        globalMax[0] = Math.max(globalMax[0], node.val + leftGain + rightGain);
        return node.val + Math.max(leftGain, rightGain); // can only extend one side upward
    }

    // OPTIMAL: same core idea, using an instance field instead of array wrapper for clarity -> O(n) time, O(h) space
    private int maxPathSumOptimalResult;
    
    public int maxPathSumOptimal(TreeNode root) {
        maxPathSumOptimalResult = Integer.MIN_VALUE;
        maxGainOptimal(root);
        return maxPathSumOptimalResult;
    }
    
    private int maxGainOptimal(TreeNode node) {
        if (node == null) return 0;
        // ignore negative gains from children (treat as 0, i.e. don't include that branch)
        int leftGain = Math.max(maxGainOptimal(node.left), 0);
        int rightGain = Math.max(maxGainOptimal(node.right), 0);

        // best path THROUGH this node as the "peak" (can use both children)
        int priceNewPath = node.val + leftGain + rightGain;
        maxPathSumOptimalResult = Math.max(maxPathSumOptimalResult, priceNewPath);

        // return best path EXTENDING upward through this node (can only use one child)
        return node.val + Math.max(leftGain, rightGain);
    }
}
