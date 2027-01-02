class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }

        if (sum % 2 != 0) return false;

        int target = sum / 2;

        Set<Integer> dp = new HashSet<>();
        dp.add(0);

        for (int num : nums) {
            Set<Integer> nextDP = new HashSet<>();

            for (int t : dp) {
                nextDP.add(t);

                if (t + num == target) return true;
                if (t + num < target) nextDP.add(t + num);
            }

            dp = nextDP;
        }

        return false;
    }
}