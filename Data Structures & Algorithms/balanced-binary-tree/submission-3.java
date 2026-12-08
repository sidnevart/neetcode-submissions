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

    private boolean balanced = true;
    public boolean isBalanced(TreeNode root) {
        if (root == null){
            return true;
        }

        getDif(root);

        return balanced;
    }

    public int getDif(TreeNode node){

        if (node == null){
            return 0;
        }

        int right = getDif(node.right);
        int left = getDif(node.left);

        if (Math.abs(right - left) > 1){
            balanced = false;
        }

        return 1 + Math.max(left, right);
    }
}
