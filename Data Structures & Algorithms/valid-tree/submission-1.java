class Solution {
    public boolean validTree(int n, int[][] edges) {
        if (edges.length != n - 1){
            return false;
        }
        Map<Integer, Set<Integer>> adjMatrix = new HashMap<>();
        for (int [] edge : edges){
            int from = edge[0];
            int to = edge[1];
            adjMatrix.computeIfAbsent(from, k -> new HashSet<>()).add(to);
            adjMatrix.computeIfAbsent(to, k -> new HashSet<>()).add(from);

        }
        Set<Integer> seen = new HashSet<>();
        dfs(adjMatrix, seen, 0);
        return seen.size() == n;
    }

    public void dfs(Map<Integer, Set<Integer>> adjMatrix, Set<Integer> seen, int node){
        if (seen.contains(node)){
            return;
        }

        seen.add(node);
        if (!adjMatrix.containsKey(node)){
            return;
        }

        for (int neighbor : adjMatrix.get(node)){
            dfs(adjMatrix, seen, neighbor);
        }
    }
}
