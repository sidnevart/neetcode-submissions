class Solution {
    public int rob(int[] nums) {
        if (nums.length == 0){
            return 0;
        }

        if (nums.length == 1){
            return nums[0];
        }


        return Math.max(robRange(nums, 0, nums.length - 2), robRange(nums, 1, nums.length - 1));
    }

    public int robRange(int[] nums, int start, int end){
        if (start == end){
            return nums[start];
        }

        int[] dp = new int[nums.length];
        dp[start] = nums[start];
        dp[start + 1] = Math.max(nums[start], nums[start+1]);
        int n = nums.length;
        for (int i = start + 2; i <= end; i++){
            int left = (i - 1 + n) % n;
            dp[i] = Math.max(dp[left], dp[(i - 2 + n)%n] + nums[i]);
        } 

        return dp[end]; 
    }
}
