class Solution {
    public int numIslands(char[][] grid) {
        int islandsCount = 0;
        int[][] dirs = new int[][]{{1,0}, {-1, 0}, {0, 1}, {0, -1}};
        Set<String> seen = new HashSet<>();
        for (int i = 0; i < grid.length; i++){
            for (int j = 0; j < grid[0].length; j++){
                String key = String.valueOf(i) + "," + String.valueOf(j);
                if (!seen.contains(key) && grid[i][j] == '1'){
                    islandsCount++;
                    dfs(grid, i, j, seen, dirs);
                }
            }
        }

        return islandsCount;
    }

    public void dfs(char[][] grid, int i, int j, Set<String> seen, int[][] dirs){
        String key = String.valueOf(i) + "," + String.valueOf(j);
        if (seen.contains(key)){
            return;
        }

        if (i < 0 || i >= grid.length || j >= grid[0].length || j < 0){
            return;
        }

        seen.add(key);
        for (int [] dir : dirs){
            int r = i + dir[0];
            int c = j + dir[1];
            String k = String.valueOf(r) + "," + String.valueOf(c);
            if (!(r < 0 || r >= grid.length || c >= grid[0].length || c < 0)){
                if (grid[r][c] == '1' && !seen.contains(k)){
                    dfs(grid, r, c, seen, dirs);
                }
            }

        }
        
    }
}
