class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(nums, res, new HashSet<>(), new ArrayList<>());
        return res;
    }

    public void backtrack(int[] nums, List<List<Integer>> res, Set<Integer> seen, List<Integer> perm){
        for (int num : nums){
            if (seen.contains(num)){
                continue;
            }
            seen.add(num);
            perm.add(num);
            backtrack(nums, res, seen, perm);
            seen.remove(num);
            perm.remove(perm.size() - 1);
        }

        if (perm.size() == nums.length){
            res.add(new ArrayList<>(perm));
        }
    }


}
    