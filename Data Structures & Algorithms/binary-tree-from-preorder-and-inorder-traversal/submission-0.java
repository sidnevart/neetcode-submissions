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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        // 0   1.   2.      3.   4.  5.     6.   7.   8 
        // left cur right | left cur right | 
        // cur left right | cur left right | cur left right | 
       return build(0, preorder, inorder, 0, inorder.length - 1);
        
    }

    public TreeNode build(int idx, int [] preorder, int[] inorder, int min, int max){
        if (idx >= preorder.length || idx >= inorder.length){
            return null;
        }
        int inorderIdx = findIndex(inorder, preorder[idx]);
        if (min > max){
            return null;
        }
        TreeNode node = new TreeNode(preorder[idx]);
        int leftSize = inorderIdx - min;
        node.left = build(idx + 1, preorder, inorder, min, inorderIdx - 1);
        node.right = build(idx + 1 + leftSize, preorder, inorder, inorderIdx + 1, max);
        return node;

    }

    public static int findIndex(int a[], int t){
        if (a == null)
            return -1;

        int len = a.length;
        int i = 0;

        // traverse in the array
        while (i < len) {

            // if the i-th element is t
            // then return the index
            if (a[i] == t) {
                return i;
            }
            else {
                i = i + 1;
            }
        }
      
        return -1;
    }

}
