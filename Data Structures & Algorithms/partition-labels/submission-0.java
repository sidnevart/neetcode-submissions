class Solution {
    public List<Integer> partitionLabels(String s) {
        Map<Character, Integer> lastAccurance = new HashMap<>();
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < s.length(); i++){
            lastAccurance.put(s.charAt(i), i);
        }
        int start = 0;
        int end = 0;
        for (int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            end = Math.max(end, lastAccurance.get(c));
            if (i == end){
                ans.add(end - start + 1);
                start = end + 1;
            }
        }

        return ans;

    }
}

/*
0 1 2 3 4 5 6 7 8 9 10 11 12
x y x x y z b z b b i  s  l

x: 3
y: 4
z: 7
b: 9
i: 10
s: 11
l: 12

start = 0
end = 0
0)
end = 3
i != end so dont change start and dont add anything to ans
1) end = 4
2) end = 4
3)..
4)i==end:
ans.add(end - start + 1);
start = end + 1`;
*/
