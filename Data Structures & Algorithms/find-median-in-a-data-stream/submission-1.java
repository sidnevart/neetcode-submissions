class MedianFinder {

    PriorityQueue<Integer> minHeap;
    PriorityQueue<Integer> maxHeap;

    public MedianFinder() {
        minHeap = new PriorityQueue<>();
        maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b, a));

    }
    
    public void addNum(int num) {
        if (!maxHeap.isEmpty() && num > maxHeap.peek()){
            minHeap.offer(num);
        } else {
            maxHeap.offer(num);
        }

        if (Math.abs(minHeap.size() - maxHeap.size()) > 1){
            if (minHeap.size() > maxHeap.size()){
                maxHeap.offer(minHeap.poll());
            } else {
                minHeap.offer(maxHeap.poll());
            }
        }
    }
    
    public double findMedian() {
        if (maxHeap.size() == minHeap.size()){
            return (double) (minHeap.peek() + maxHeap.peek()) / 2;
        }

        if (maxHeap.size() > minHeap.size()){
            return maxHeap.peek();
        } 

        return minHeap.peek();
    }
}
