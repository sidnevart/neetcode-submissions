class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int rows = heights.length;
        int cols = heights[0].length;
        boolean[][] pacific = new boolean[rows][cols];
        boolean[][] atlantic = new boolean[rows][cols];
        int[][] dirs = new int[][]{{1,0},{-1,0},{0,-1},{0,1}};

        // atlantics/pacific by columns
        for (int c = 0; c < cols; c++){
            dfs(heights, atlantic, rows - 1, c, heights[rows-1][c], dirs);
            dfs(heights, pacific, 0, c, heights[0][c], dirs);

        }

        // atlantics/pacific by rows
        for (int r = 0; r < rows; r++){
            dfs(heights, atlantic, r, cols - 1, heights[r][cols - 1], dirs);
            dfs(heights, pacific, r, 0, heights[r][0], dirs);
        }

        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < rows; i++){
            for (int j = 0; j < cols; j++){
                if (pacific[i][j] && atlantic[i][j]){
                    List<Integer> h = new ArrayList<>();
                    h.add(i);
                    h.add(j);
                    res.add(h);
                }
            }
        }

        return res;
    }

    public void dfs(int[][] heights, boolean[][] ocean, int row, int col, int prev, int[][] dirs){
        int rows = heights.length;
        int cols = heights[0].length;
        if (row < 0 || row >= rows || col < 0 || col >= cols){
            return;
        }

        if(ocean[row][col]){
            return;
        }

        if (heights[row][col] >= prev){
            ocean[row][col] = true;
        } else {
            return;
        }

        for (int[] dir : dirs){
            int nr = row + dir[0];
            int nc = col + dir[1];
            dfs(heights, ocean, nr, nc, heights[row][col], dirs);
        }
    }
}
