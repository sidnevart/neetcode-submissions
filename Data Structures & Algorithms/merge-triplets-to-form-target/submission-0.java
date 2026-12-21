class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        boolean [] result = new boolean[3];
        for (int[] triplet : triplets){
            if (triplet[0] > target[0] || triplet[1] > target[1] || triplet[2] > target[2]){
                continue;
            }
            result[0] = result[0] ? true : triplet[0] == target[0];
            result[1] = result[1] ? true : triplet[1] == target[1];
            result[2] = result[2] ? true : triplet[2] == target[2];
            
            if (result[0] && result[1] && result[2]){
                return true;
            }
        }

        return false;
    }
}
