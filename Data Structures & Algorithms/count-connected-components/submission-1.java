class Solution {
    public int countComponents(int n, int[][] edges) {
        Map<Integer, Set<Integer>> adj = new HashMap<>();
        for (int[] edge : edges){
            int one = edge[0];
            int two = edge[1];
            adj.computeIfAbsent(one, k -> new HashSet<>()).add(two);
            adj.computeIfAbsent(two, k -> new HashSet<>()).add(one);
        }

        Set<Integer> seen = new HashSet<>();
        int components = 0;
        for (int node = 0; node < n; node++){
            if (!seen.contains(node)){
                components++;
                dfs(adj, seen, node);
            }
        }

        return components;
    }

    public void dfs(Map<Integer, Set<Integer>> adj, Set<Integer> seen, int node){
        if (seen.contains(node)){
            return;
        }
        if (!adj.containsKey(node)){
            return;
        }
        seen.add(node);
        for (int neighbor : adj.get(node)){
            dfs(adj, seen, neighbor);
        }
    }
}
