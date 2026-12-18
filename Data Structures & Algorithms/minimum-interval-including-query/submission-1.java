class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        int[][] queryMap = new int[queries.length][2];
        for (int i = 0; i < queries.length; i++){
            queryMap[i][0] = queries[i];
            queryMap[i][1] = i;
        }

        Arrays.sort(queryMap, (a, b) -> Integer.compare(a[0], b[0]));
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a,b) -> Integer.compare(a[0], b[0])); // length, endPoint
        int nextInterval = 0;
        int[] result = new int[queries.length];

        for (int[] queryPair : queryMap){
            int query = queryPair[0];
            int queryIdx = queryPair[1];
            while (nextInterval < intervals.length && query >= intervals[nextInterval][0]){
                int intervalLength = intervals[nextInterval][1] - intervals[nextInterval][0] + 1;
                int end = intervals[nextInterval][1];
                minHeap.offer(new int[]{intervalLength, end});
                nextInterval++;
            }

            while(!minHeap.isEmpty() && minHeap.peek()[1] < query){
                minHeap.poll();
            }

            if (minHeap.isEmpty()){
                result[queryIdx] = -1;
            } else {
                result[queryIdx] = minHeap.peek()[0];
            }
        }

        return result;
    }
}
