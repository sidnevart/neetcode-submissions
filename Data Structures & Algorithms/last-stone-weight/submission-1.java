class Solution {
    public int lastStoneWeight(int[] stones) {
        int k = 2;
        PriorityQueue<Integer> heap = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
        for (int stone : stones){
            heap.offer(stone);
        }

        while (heap.size() > 1){
            int y = heap.poll();
            int x = heap.poll();
            if (x < y){
                heap.offer(y - x);
            }
        }

        return heap.size() == 0 ? 0 : heap.peek();
    }
}
