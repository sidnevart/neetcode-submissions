class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        int overlapping = 0;
        int[] interval = intervals[0];
        for (int i = 1; i < intervals.length; i++){
            if (intervals[i][0] < interval[1] && interval[0] < intervals[i][1]){
                overlapping++;
            } else {
                interval = intervals[i];
            }
        }
        return overlapping;
    }
}

/*
1,2 2,4
1,100 11,22 1,11 2,12
by end: 1,11 2,12 11,22 1,100 (why?)
cur=1,22
overlap = 2
1) 2,12
2 < 11 && 1 < 12
++
cur = 1,12
2) 11,22
1 < 22 and 11 < 12
++
cur = 1,22
*/