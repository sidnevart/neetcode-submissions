class KthLargest {

    PriorityQueue<Integer> heap;
    int k;
    int staticSize = 0;
    public KthLargest(int k, int[] nums) {
        this.heap = new PriorityQueue<>((a,b) -> Integer.compare(a, b));
        this.k = k;
        staticSize = nums.length;
        for (int num : nums){
            add(num);
        }
    }
    
    public int add(int val) {
        heap.offer(val);
        if (heap.size() > k){
            heap.poll();
        }

        return heap.peek();
    }
}
