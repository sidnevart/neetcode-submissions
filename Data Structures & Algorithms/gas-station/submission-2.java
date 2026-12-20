    class Solution {
        public int canCompleteCircuit(int[] gas, int[] cost) {
            int tank = 0;
            int totalBalance = 0;
            int ans = 0;
            for (int i = 0; i < cost.length; i++){
                totalBalance += gas[i] - cost[i];
                tank += gas[i] - cost[i];
                if (tank < 0){
                    tank = 0;
                    ans = i + 1;
                } 
            }

            return totalBalance < 0 ? -1 : ans;
        }
    }   

    /*
    0) tank = 1, spent = 3
    1) tank = 3, spend = 7
    2) tank = 6, spent = 12
    3) tank = 10, spent = 13
    4) tank = 15, spent = 15
    */