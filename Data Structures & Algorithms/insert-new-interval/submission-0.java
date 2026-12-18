class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();
        int idx = 0;
        while (idx < intervals.length 
    && intervals[idx][1] < newInterval[0]){
            result.add(intervals[idx]);
            idx++; 
        }

        int[] insertInterval = newInterval;
        int insertPos = idx;
        while (idx < intervals.length && insertInterval[1] >= intervals[idx][0]){
            insertInterval[0] = Math.min(insertInterval[0], intervals[idx][0]);
            insertInterval[1] = Math.max(insertInterval[1], intervals[idx][1]);
            idx++;
        }

        result.add(insertInterval);
        
        while (idx < intervals.length){
            result.add(intervals[idx]);
            idx++;
        }

        return result.toArray(new int[result.size()][2]);
    }
}

/*
1,3 4,6
---
    ---
123 456 

overlaps if end1 >= start2

1 3 
2 <= 3 cant skip 
you merge 
1 5

new = (10,13) (0,4) (24, 25)
1,2 3,5 9,11 12,14 16,19 21,23

res: 0,4 3,5 9,11 12,14 16,19 21,23

*/