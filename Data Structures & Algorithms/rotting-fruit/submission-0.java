class Solution {
    public int orangesRotting(int[][] grid) {
        int minutes = 0;
        int [][] dirs = new int[][]{{1,0},{-1,0},{0,-1},{0,1}};
        int fruits = 0;
        int rotten = 0;
        Queue<int[]> queue = new ArrayDeque<>();
        for (int i = 0; i < grid.length; i++){
            for (int j = 0; j < grid[0].length; j++){
                if (grid[i][j] == 2){
                    queue.offer(new int[]{i,j, 0});
                    rotten++;
                } 
                if (grid[i][j] != 0){
                    fruits++;
                }
            }
        }

        while (!queue.isEmpty()){
            int[] cell = queue.poll();
            int row = cell[0];
            int col = cell[1];
            int min = cell[2];
            for (int[] dir : dirs){
                int nrow = row + dir[0];
                int ncol = col + dir[1];
                if (nrow < grid.length && nrow >= 0 && ncol < grid[0].length && ncol >= 0 && grid[nrow][ncol] == 1){
                    queue.offer(new int[]{nrow, ncol, min + 1});
                    grid[nrow][ncol] = 2;
                    rotten++;
                }
            }
            minutes = min;

        }

        return rotten == fruits ? minutes : -1;
    }
}
