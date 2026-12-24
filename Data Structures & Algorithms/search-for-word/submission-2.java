class Solution {
    public boolean exist(char[][] board, String word) {
        Map<String, Boolean> seen = new HashMap<>();
        for (int i = 0 ;  i < board.length; i++){
            for (int j = 0; j < board[0].length; j++){
                String key = String.valueOf(i + "," + j);
                if (!seen.containsKey(key)){
                    if (backtrack(board, seen, "", i, j, 0, word)){
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean backtrack(char[][] board, Map<String, Boolean> seen, String current, int i, int j, int wordIdx, String word){
        if (wordIdx == word.length()){
            return true;
        }

        if (i >= board.length || i < 0 || j >= board[0].length || j < 0){
            return false;
        }
        
        String key = String.valueOf(i + "," + j);
        if (seen.containsKey(key)){
            return false;
        }

        char letter = board[i][j];
        int nextWordIdx = wordIdx + 1;

        if (word.charAt(wordIdx) != board[i][j]){
            return false;
        }

        seen.put(key, true);


        boolean res = (
            backtrack(board, seen, current + letter, i + 1, j, nextWordIdx, word) ||
            backtrack(board, seen, current + letter, i - 1, j, nextWordIdx, word) ||
            backtrack(board, seen, current + letter, i, j + 1, nextWordIdx, word) ||
            backtrack(board, seen, current + letter, i, j - 1, nextWordIdx, word)
        );
        seen.remove(key);
        return res;
    }
}
