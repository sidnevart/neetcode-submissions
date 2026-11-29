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
    public List<Integer> preorderTraversal(TreeNode root) {
        if (root == null){
            return new ArrayList<>();
        }
        List<Integer> nodes = new ArrayList<>();
        nodes.add(root.val);
        preorder(root.left, nodes);
        preorder(root.right, nodes);
        return nodes;
    }

    public void preorder(TreeNode node, List<Integer> nodes){
        if (node == null){
            return;
        }

        nodes.add(node.val);
        preorder(node.left, nodes);
        preorder(node.right, nodes);

    }
}