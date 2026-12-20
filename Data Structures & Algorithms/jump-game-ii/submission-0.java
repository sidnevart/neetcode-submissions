class Solution {
    public int jump(int[] nums) {
        int maxReach = 0;
        int currentJumpEnd = 0;
        int jumpCnt = 0;
        for (int i = 0; i < nums.length - 1; i++){
            maxReach = Math.max(nums[i] + i, maxReach);

            if (i == currentJumpEnd){
                currentJumpEnd = maxReach;
                jumpCnt++;
            }



        }

        return jumpCnt;
    }
}

/*
cj = 2
mr = 2
2 4 1 1 1 1
0)
jc = 1
1) 
jc = 1
cj = 5

*/

