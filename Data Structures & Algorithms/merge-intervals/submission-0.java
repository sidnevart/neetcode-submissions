class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> result = new ArrayList<>();
        int[] curInterval = intervals[0];
        for (int i = 1; i < intervals.length; i++){
            if (intervals[i][0] <= curInterval[1]){
                curInterval[0] = Math.min(curInterval[0], intervals[i][0]);
                curInterval[1] = Math.max(curInterval[1], intervals[i][1]);
            } else {
                result.add(curInterval);
                curInterval = intervals[i];
            }
        }
        result.add(curInterval);
        return result.toArray(new int[result.size()][2]);

    }
}

/*
1,3 1,5 6,7 8,10 9,11 13,15
    1,5 6,7 8,10 

res = [(1,5), (6,7)]
1)
cur = 1,3
1 <= 1
cur = 1,5
2) cur = 6,7
3) cur = 8,10
4) cur = 8,11
5) 
*/
