class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        Map<Integer, Set<Integer>> adj = new HashMap<>();
        Set<Integer> seen = new HashSet<>();
        int[] res = new int[2];
        for (int[] edge : edges){
            boolean reachable = canReach(edge[0], edge[1], adj, seen);
            if (reachable){
                res = edge;
                break;
            }
            adj.computeIfAbsent(edge[0], k -> new HashSet<>()).add(edge[1]);
            adj.computeIfAbsent(edge[1], k -> new HashSet<>()).add(edge[0]);
        }

        return res;
    }

    public boolean canReach(int curNode, int dest, Map<Integer, Set<Integer>> adj, Set<Integer> seen){
        if (curNode == dest){
            return true;
        }

        if (!adj.containsKey(curNode) || !adj.containsKey(dest)){
            return false;
        }
        if (seen.contains(curNode)){
            return false;
        }
        seen.add(curNode);
        for (int neighbor : adj.get(curNode)){
            boolean found = canReach(neighbor, dest, adj, seen);
            if (found){
                return true;
            }
        }
        seen.remove(curNode);
        return false;
    }
}
