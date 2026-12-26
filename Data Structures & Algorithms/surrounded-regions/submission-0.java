class Solution {
    public void solve(char[][] board) {
        int[][] dirs = new int[][]{{1,0},{-1,0}, {0,1}, {0,-1}};
        int n = board.length;
        int m = board[0].length;

        for (int i = 0; i < n; i++){
            dfs(board, i, m - 1, dirs);
            dfs(board, i, 0, dirs);
        }

        for (int i = 0; i < m; i++){
            dfs(board, n - 1, i, dirs);
            dfs(board, 0, i, dirs);
        }

        for (int i = 0; i < board.length; i++){
            for (int j = 0; j < board[0].length; j++){
                if (board[i][j] == '$'){
                    board[i][j] = 'O';
                } else if (board[i][j] == 'O'){
                    board[i][j] = 'X';
                }
            }
        }

    }

    public void dfs(char[][] board, int r, int c, int[][] dirs){
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length){
            return;
        }

        if (board[r][c] != 'O' || board[r][c] == 'X'){
            return;
        }

        board[r][c] = '$';
        for (int[] dir : dirs){
            int nr = r + dir[0];
            int nc = c + dir[1];
            dfs(board, nr, nc, dirs);
        }
    }

}
