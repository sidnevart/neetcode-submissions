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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (root == null && subRoot == null){
            return true;
        }
        if (root == null && subRoot != null){
            return false;
        }

        if (root.val == subRoot.val){
            if (checkSubtree(root, subRoot)){
                return true;
            }
        }

        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);         

    }

    public boolean checkSubtree(TreeNode node, TreeNode subNode){
        if (subNode == null && node == null){
            return true;
        }
        if (subNode == null || node == null){
            return false;
        }

        if (subNode.val != node.val){
            return false;
        } 

        return checkSubtree(node.left, subNode.left) && checkSubtree(node.right, subNode.right);
    }
}
