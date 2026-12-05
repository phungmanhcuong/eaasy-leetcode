class Solution {
    public int hardestWorker(int n, int[][] logs) {
        int best = -1;
        int longest = -1;
        int prev = 0; // the previous task ended here
        for (int[] log : logs) {
            int length = log[1] - prev;
            if (length > longest || (length == longest && log[0] < best)) { // ties: the smaller id
                longest = length;
                best = log[0];
            }
            prev = log[1];
        }
        return best;
    }
}
