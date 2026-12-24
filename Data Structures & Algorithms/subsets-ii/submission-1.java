class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        backtracking(0, new ArrayList<>(), nums, res);
        return res;
    }

    public void backtracking(int curIdx, List<Integer> subset, int []nums, List<List<Integer>> res){
        if (curIdx >= nums.length){
            res.add(new ArrayList<Integer>(subset));
            return;
        }

        int cnt = curIdx;
        while (cnt < nums.length && nums[cnt] == nums[curIdx]){
            cnt++;
        }
        backtracking(cnt, new ArrayList<Integer>(subset), nums, res);
        subset.add(nums[curIdx]);
        backtracking(curIdx + 1, new ArrayList<Integer>(subset), nums, res);
    }
}
