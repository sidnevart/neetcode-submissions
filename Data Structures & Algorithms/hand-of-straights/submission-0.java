class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int num : hand){
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        List<Integer> keysSorted = new ArrayList<>(freqMap.keySet());
        Collections.sort(keysSorted);

        for (int key : keysSorted){
            while (freqMap.get(key) > 0){
                for (int i = key; i < key + groupSize; i++){
                    if (!freqMap.containsKey(i) || freqMap.get(i) == 0){
                        return false;
                    }
                    freqMap.put(i, freqMap.get(i) - 1);
                }
            }
        }

        return true;
    }
}
