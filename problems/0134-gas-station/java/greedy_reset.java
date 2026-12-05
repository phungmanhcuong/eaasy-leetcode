class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int total = 0; // balance over the whole circle
        int tank = 0; // balance since the current candidate start
        int start = 0;
        for (int i = 0; i < gas.length; i++) {
            int gain = gas[i] - cost[i];
            total += gain;
            tank += gain;
            if (tank < 0) {
                // no station from `start` to i can be the answer: begin again after i
                start = i + 1;
                tank = 0;
            }
        }
        return total >= 0 ? start : -1;
    }
}
