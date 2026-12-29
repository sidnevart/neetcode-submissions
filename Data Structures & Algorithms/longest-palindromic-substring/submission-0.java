class Solution {
    public String longestPalindrome(String s) {
        int [] res = new int[]{0,0};

        for (int i = 0; i < s.length(); i++){
            int left = i;
            int right = i;
            expand(s, left, right, res);
            expand(s, left, right + 1, res);
        }

        return s.substring(res[0], res[1] + 1);
    }

    public void expand(String s, int left, int right, int[] res){
        while (
                right < s.length() && 
                left >= 0 && 
                s.charAt(left) == s.charAt(right) 
        ){
            if (res[1] - res[0] + 1 <= right - left + 1){
                res[0] = left;
                res[1] = right;
            }
            right++;
            left--;
        }
    }
}
