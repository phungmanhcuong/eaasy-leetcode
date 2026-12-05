class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int n = gas.length;
        int balance = 0; // fuel after leaving station i when starting from station 0 (may go negative)
        int lowest = 0; // the lowest balance seen, counting the start
        int lowestAt = -1; // index after which that lowest balance occurs
        for (int i = 0; i < n; i++) {
            balance += gas[i] - cost[i];
            if (balance < lowest) {
                lowest = balance;
                lowestAt = i;
            }
        }
        if (balance < 0) {
            return -1;
        }
        return (lowestAt + 1) % n; // start where the balance is at its minimum: it never goes lower again
    }
}
