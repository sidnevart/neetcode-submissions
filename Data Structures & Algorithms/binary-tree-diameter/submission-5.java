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
    private int maxDiametr = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        countDiametr(root);
        return maxDiametr;

    }

    public int countDiametr(TreeNode node){
        if (node == null){
            return 0;
        }

        int left = countDiametr(node.left);
        int right = countDiametr(node.right);

        maxDiametr = Math.max(left + right, maxDiametr);

        return 1 + Math.max(left,right);
    }
}
