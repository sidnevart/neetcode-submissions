class Solution {
    public int lengthOfLIS(int[] nums) {
        int[] dp = new int[nums.length];
        int res = 1;
        for (int i = 0; i < nums.length; i++){
            dp[i] = 1;
            for (int j = 0; j < i; j++){
                if (nums[j] < nums[i]){
                    dp[i] = Math.max(dp[i], 1 + dp[j]);
                }
            }
            res = Math.max(res, dp[i]);
        }
        return res;
    }

    public int dfs (int index, int[] nums, int [] memo){
        if (memo[index] != 0){
            return memo[index];
        }
        int maxLength = 1;
        for (int j = index + 1; j < nums.length; j++){
            if (nums[j] > nums[index]){
                maxLength = Math.max(maxLength, 1 + dfs(j, nums, memo));
            }
        }
        memo[index] = maxLength;
        return maxLength;
    }
}
