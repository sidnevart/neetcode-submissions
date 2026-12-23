class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(0, 0, candidates, target, res, new ArrayList<>());
        return res;
    }

    public void backtrack(int idx, int sum, int[] candidates, int target, List<List<Integer>> res, List<Integer> subset){

        if (sum == target){
            res.add(new ArrayList<>(subset));
            return;
        }

        if (idx >= candidates.length || sum > target){
            return;
        }


        subset.add(candidates[idx]);
        backtrack(idx + 1, sum + candidates[idx], candidates, target, res, subset);
        subset.remove(subset.size() - 1);
        int counter = idx;
        while (counter < candidates.length && candidates[counter] == candidates[idx]){
            counter++;
        }
        backtrack(counter, sum, candidates, target, res, subset);

    }
}
