class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        backtracking(0, subset, nums, result);
        return result;

    }

    public void backtracking(int curIdx, List<Integer> subset, int []nums, List<List<Integer>> res){
        if (curIdx >= nums.length){
            res.add(new ArrayList<Integer>(subset));
            return;
        }

        backtracking(curIdx + 1, new ArrayList<Integer>(subset), nums, res);
        subset.add(nums[curIdx]);
        backtracking(curIdx + 1, new ArrayList<Integer>(subset), nums, res);
    }
}
