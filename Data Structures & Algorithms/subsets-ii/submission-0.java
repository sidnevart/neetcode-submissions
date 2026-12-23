class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Set<String> subsets = new HashSet<>();
        backtracking(0, new ArrayList<>(), nums, res, subsets);
        return res;
    }

    public void backtracking(int curIdx, List<Integer> subset, int []nums, List<List<Integer>> res, Set<String> subsets){
        if (curIdx >= nums.length){
            StringBuilder sb = new StringBuilder();
            Collections.sort(subset);
            String prefix = "";
            for (int num : subset) {
                sb.append(prefix);
                prefix = ",";
                sb.append(String.valueOf(num));
            }
            String key = sb.toString();
            if (!subsets.contains(key)){
                res.add(new ArrayList<Integer>(subset));
                subsets.add(key);
            }
            return;
        }

        backtracking(curIdx + 1, new ArrayList<Integer>(subset), nums, res, subsets);
        subset.add(nums[curIdx]);
        backtracking(curIdx + 1, new ArrayList<Integer>(subset), nums, res, subsets);
    }
}
