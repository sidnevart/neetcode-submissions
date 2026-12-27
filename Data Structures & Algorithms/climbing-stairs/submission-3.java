class Solution {

    public int climbStairs(int n) {
        
        int prev_0 = 1;
        int prev_1 = 1;
        for (int i = 2; i <= n; i++){
            int cur = prev_0 + prev_1;
            prev_0 = prev_1;
            prev_1 = cur;
        }
        return prev_1;
    }
}
