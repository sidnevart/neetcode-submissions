class Solution {
    public int maxSubArray(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        int curSum = 0;
        for (int i = 0; i < nums.length; i++){
            if (curSum + nums[i] > nums[i]){
                curSum += nums[i];
            } else {
                curSum = nums[i];
            }
            maxSum = Math.max(maxSum, curSum);
        }

        return maxSum;
    }
}

/*
maxSum = 0;
0) 2 2
1) 2 -1
2) 2 4
3) 2 2
4) 2 4
5) 2 5
6) 2 4
7) 2 8


1 2 -4 -5 13 12 -5 4 26 1 
  3
prefix
0) 1 
1) 3
2) -1
3) -6
4) 7
5) 19
6) 14
7) 18
8) 44
9) 45

*/