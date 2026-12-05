class Solution {
    public double averageWaitingTime(int[][] customers) {
        long free = 0; // the time the chef finishes the current order
        long totalWait = 0;
        for (int[] c : customers) {
            long start = Math.max(free, c[0]); // the chef starts when both are ready
            free = start + c[1];
            totalWait += free - c[0]; // from arrival until the food is done
        }
        return (double) totalWait / customers.length;
    }
}
