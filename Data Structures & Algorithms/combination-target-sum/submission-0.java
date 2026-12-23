class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(0, 0, nums, target, res, new ArrayList<>());
        return res;

    }

    public void backtrack(int idx, int sum, int[] nums, int target, List<List<Integer>> res, List<Integer> subset){

        if (sum == target){
            res.add(new ArrayList<Integer>(subset));
            return;
        }

        if (idx >= nums.length || sum > target){
            return;
        }

        subset.add(nums[idx]);
        backtrack(idx, sum + nums[idx], nums, target, res, subset);
        subset.remove(subset.size() - 1);
        backtrack(idx + 1, sum, nums, target, res, subset);
            
    }
}
