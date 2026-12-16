class Solution {
    public int leastInterval(char[] tasks, int n) { 
        PriorityQueue<Integer> heap = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
        Queue<int[]> queue = new ArrayDeque<>();

        int time = 0;
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : tasks){
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : freq.entrySet()){
            heap.offer(entry.getValue());
        }

        while (!queue.isEmpty() || !heap.isEmpty()){
            if (!queue.isEmpty() && queue.peek()[1] == time) {
                heap.offer(queue.poll()[0]);
            }
            if (!heap.isEmpty()){
                int taskFreq = heap.poll();
                if (taskFreq - 1 != 0){
                    queue.offer(new int[]{taskFreq - 1, time + 1 + n});
                }
            }
            time++;
        } 

        return time;
    }
}
// X - 2; Y - 2
// X time + 1, [1]
// X