class Solution {
    public void islandsAndTreasure(int[][] grid) {
        Queue<int[]> queue = new ArrayDeque<>();
        int[][] dirs = new int[][]{{1,0},{-1,0},{0,1},{0,-1}};

        for (int i = 0; i < grid.length; i++){
            for (int j = 0; j < grid[0].length; j++){
                if (grid[i][j] == 0){
                    queue.offer(new int[]{i,j});
                }
            }
        }

        while (!queue.isEmpty()){
            int[] cell = queue.poll();
            int row = cell[0];
            int col = cell[1];
            for (int[] dir : dirs){
                int newRow = row + dir[0];
                int newCol = col + dir[1];
                if (newRow >= 0 && newRow < grid.length && newCol >= 0 && newCol < grid[0].length && grid[newRow][newCol] == Integer.MAX_VALUE){
                    queue.offer(new int[]{newRow, newCol});
                    grid[newRow][newCol] = grid[row][col] + 1;
                }
            }
        }
    }
}
