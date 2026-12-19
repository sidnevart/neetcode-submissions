class Solution {
    public boolean canJump(int[] nums) {
        int maxReach = 0;
        for (int i = 0; i < nums.length; i++){
            if (maxReach < i){
                return false;
            }
            maxReach = Math.max(maxReach, i + nums[i]);
        }

        return maxReach >= nums.length - 1;
    }
}

/*
curAvailableSteps = nums[0] = 1;
lastPos = 0

2
curAvailableSteps -= (curPos - lastPos);

curAvailableSteps += nums[curPos];
if 0 -> 
          1 0 
          +1 
nums=[1,2,0,3,0,0,0,0]
        | | |
      2 3 1 0
          3 2 1
*/
