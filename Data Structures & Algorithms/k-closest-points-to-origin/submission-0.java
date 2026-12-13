class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> heap = new PriorityQueue<>(
            (a, b) -> {
                double aDistanceBeforeOrig = Math.sqrt(Math.pow((a[0] - 0),2) + Math.pow((a[1] - 0), 2));
                double bDistanceBeforeOrig = Math.sqrt(Math.pow((b[0] - 0),2) + Math.pow((b[1] - 0), 2));
                
                return Double.compare(bDistanceBeforeOrig, aDistanceBeforeOrig);
            }
        );

        for (int[] point : points){
            heap.offer(point);
            if (heap.size() > k){
                heap.poll();
            }
        }
        int[][] ans = new int[k][2];
        int idx = 0;
        for (int[] point : heap){
            ans[idx][0] = point[0];
            ans[idx][1] = point[1];
            idx++;
        }
        
        return ans;
    }
}
