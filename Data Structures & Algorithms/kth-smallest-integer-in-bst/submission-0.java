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
    List<Integer> inorderTree = new ArrayList<>();
    public int kthSmallest(TreeNode root, int k) {
        dfs(root);
        return inorderTree.get(k - 1);
    }

    public void dfs(TreeNode node){
        if (node == null){
            return;
        }
        dfs(node.left);
        inorderTree.add(node.val);
        dfs(node.right);

    }
}
