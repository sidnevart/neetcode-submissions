class Solution {
    int maxArea = 0;
    public int maxAreaOfIsland(int[][] grid) {
        Set<String> seen = new HashSet<>();
        int[][] dirs = new int[][]{{1, 0}, {0, 1}, {-1, 0}, {0, -1}};
        for (int i = 0; i < grid.length; i++){
            for (int j = 0; j < grid[0].length; j++){
                String key = i + "," + j;
                if (!seen.contains(key) && grid[i][j] == 1){
                    maxArea = Math.max(maxArea, dfs(grid, i, j, seen, dirs));
                }
            }
        }
        return maxArea;
    }

    public int dfs(int[][] grid, int i, int j, Set<String> seen, int[][] dirs){
        String key = i + "," + j;

        if (i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || seen.contains(key) || grid[i][j] == 0){
            return 0;
        }

        seen.add(key);
        int islandArea = 1;
        for (int [] dir : dirs){
            int r = i + dir[0];
            int c = j + dir[1];
            islandArea += dfs(grid, r, c, seen, dirs);
        }

        return islandArea;
    }
}
