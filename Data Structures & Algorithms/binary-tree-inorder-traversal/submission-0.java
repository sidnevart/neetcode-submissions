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
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> nodes = new ArrayList<>();
        if (root == null){
            return new ArrayList<>();
        }
        inorderDFS(root.left, nodes);
        nodes.add(root.val);
        inorderDFS(root.right, nodes);
        return nodes;

    }

    public void inorderDFS(TreeNode node, List<Integer> nodes){
        if (node == null){
            return;
        }
        
        inorderDFS(node.left, nodes);
        nodes.add(node.val);
        inorderDFS(node.right, nodes);
    }
}