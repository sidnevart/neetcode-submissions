class Solution {
    public int numDecodings(String s) {
        if (s.length() == 0){
            return 0;
        }
        int[] dp = new int[s.length() + 1];
        dp[0] = 1;
        dp[1] = s.charAt(0) != '0' ? 1 : 0;

        for (int i = 2; i <= s.length(); i++){
            int ith = Integer.parseInt(String.valueOf(s.charAt(i - 1)));
            if (ith <= 9 && ith > 0){
                dp[i] += dp[i - 1];
            }
            int twodigit = Integer.parseInt(String.valueOf(s.substring(i - 2, i)));
            if (twodigit > 9 && twodigit <= 26){
                dp[i] += dp[i - 2];
            }
        }

        return dp[s.length()];
    }
}
