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
        if (root == null){
            return false;
        }

        if (isSameTree(root, subRoot)){
            return true;
        }

        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }

    public boolean isSameTree(TreeNode rootNode, TreeNode subRootNode){ 
        if (rootNode == null && subRootNode == null){
            return true;
        }

        if (rootNode == null || subRootNode == null){
            return false;
        }

        if (rootNode.val != subRootNode.val){
            return false;
        }

        return isSameTree(rootNode.left, subRootNode.left) && isSameTree(rootNode.right, subRootNode.right);
    }
}
/*
        1
    2       3
4     5

        
    2       
4     5


    1
1

    1

*/

