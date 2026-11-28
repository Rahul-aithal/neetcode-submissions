class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totalGas = 0;
        int totalCost = 0;

        for(int i = 0;i<gas.length;i++){
            totalGas +=gas[i];
            totalCost +=cost[i];
        }
        if(totalCost>totalGas) return -1;

        totalCost = 0;
        int startIdx = 0;
        for(int i = 0;i<gas.length;i++){
            totalCost += (gas[i]-cost[i]);

            if(totalCost<0){
                startIdx = i+1;
                totalCost = 0;
            }
        }
        return startIdx;
    }
}
