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
    private int good = 0;
    public int goodNodes(TreeNode root) {
        isGood(root, Integer.MIN_VALUE);
        return good;
    }

    public void isGood(TreeNode node, int val){
        if (node == null){
            return;
        }
        int nextVal = val;
        if (node.val >= val){
            good++;
            nextVal = node.val;
        }

        isGood(node.left, nextVal);
        isGood(node.right, nextVal);

    }
}
