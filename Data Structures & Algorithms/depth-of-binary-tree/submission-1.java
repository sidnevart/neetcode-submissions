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
    private int maximumDepth = 0;
    public int maxDepth(TreeNode root) {
        if (root == null){
            return 0;
        }

        return depth(root);
    }

    public int depth(TreeNode node){
        if (node == null){
            return 0;
        }

        int left = depth(node.left);
        int right = depth(node.right);
        maximumDepth = Math.max(left + right, maximumDepth);

        return 1 + Math.max(left, right);
    }
}
