/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    Map<Node, Node> map = new HashMap<>();
    public Node cloneGraph(Node node) {
        if (node == null){
            return null;
        }
        Node cloned;
        if (!map.containsKey(node)){
            cloned = new Node(node.val);
            map.put(node, cloned);
        } else {
            cloned = map.get(node);
            return cloned;
        }

        for (Node neighbor : node.neighbors){
            Node clonedNeighbor = cloneGraph(neighbor);
            cloned.neighbors.add(clonedNeighbor);
        }

        return cloned;
    }
}