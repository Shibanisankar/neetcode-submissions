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
        int[] counter = {0};
        int[] res = {-1};
        dfs(root,counter, res, k);
        return res[0];
    }
    private static void dfs(TreeNode node, int[] counter, int[] res, int k) {
        if(node == null)
            return;
        dfs(node.left,counter,res,k);
            counter[0] = counter[0] + 1;
            if(counter[0] == k) {
                res[0] = node.val;
                return;
            }
        dfs(node.right,counter,res,k);
    }
}
