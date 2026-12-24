class Solution {
    public List<String> letterCombinations(String digits) {
        if (digits.length() == 0){
            return new ArrayList<>();
        }
        List<String> combinations = new ArrayList<>();
        Map<Character, String> map = Map.of(
            '2', "abc",
            '3', "def",
            '4', "ghi",
            '5', "jkl",
            '6', "mno",
            '7', "pqrs",
            '8', "tuv",
            '9', "wxyz"
        );
        combinations.add("");
        for (char digit : digits.toCharArray()){
            List<String> next = new ArrayList<>();
            for (String comb : combinations){
                for (char c: map.get(digit).toCharArray()){
                    next.add(comb + c);
                }
            }
            combinations = next;
        }

        return combinations;
    }
}
