class Solution {
    public List<String> generateParenthesis(int n) {   
        List<String> res = new ArrayList<>();
        backtrack("", n, 0, 0, res);
        return res;
    }

    public void backtrack(String current, int n, int open, int close, List<String> res) 
    {
        if (open == close && open == n){
            res.add(current);
            return;
        }

        if (open < close){
            return;
        }

        if (open == n){
            backtrack(current + ')', n, open, close + 1, res);
        } else if (close <= open && open < n){
            backtrack(current + ')', n, open, close + 1, res);
            backtrack(current + '(', n, open + 1, close, res);

        } 

        
    }
}
