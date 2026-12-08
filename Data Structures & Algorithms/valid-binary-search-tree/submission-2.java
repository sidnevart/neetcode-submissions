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
    public boolean isValidBST(TreeNode root) {
        // right nodes not less than root and greater than parent
        // left nodes not greater than root and less than parent
        return check(root.left, Integer.MIN_VALUE, root.val) && check(root.right, root.val, Integer.MAX_VALUE);
    }
/*
        32
       /  \
     26    47
    /        \
  19          56
    \
     27

*/
    public boolean check(TreeNode node, long min, long max){
        if (node == null){
            return true;
        }

        if (node.val <= min || node.val >= max){
            return false;
        }

        return check(node.left, min, node.val) && check(node.right, node.val, max) ;
    }

}
