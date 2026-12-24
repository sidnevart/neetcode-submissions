class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> res = new ArrayList<>();
        backtrack(0, res, s, new ArrayList<>(), "");
        return res;
    }

    public void backtrack(int index, List<List<String>> res, String s, List<String> palindromes, String curString){
        if (index == s.length()){
            if (curString.isEmpty()){
                res.add(new ArrayList<>(palindromes));
            }
            return;
        }

        char c = s.charAt(index);
        if (isPalindrome((curString + c).toCharArray())){
            palindromes.add(curString + c);
            backtrack(index + 1, res, s, palindromes, "");
            palindromes.remove(palindromes.size() - 1);
            backtrack(index + 1, res, s, palindromes, curString + c);
        } else {
            backtrack(index + 1, res, s, palindromes, curString + c);
        }


    }

    public boolean isPalindrome(char[] string){
        if (string.length == 0) {
            return false;
        }
        int left = 0;
        int right = string.length - 1;
        while (left <= right){
            if (string[left] != string[right]){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
