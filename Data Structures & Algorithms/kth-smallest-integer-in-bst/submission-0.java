/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public int kthSmallest(TreeNode root, int k) {
        List<Integer> elements = new ArrayList<>();
        dfs(root,elements);
        return elements.get(k - 1);
    }
    private static void dfs(TreeNode node, List<Integer> elements) {
        if(node == null)
            return;
        dfs(node.left,elements);
        elements.add(node.val);
        dfs(node.right, elements);
    }
}
