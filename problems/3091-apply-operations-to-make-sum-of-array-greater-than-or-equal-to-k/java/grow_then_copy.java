class Solution {
    public int minOperations(int k) {
        int best = Integer.MAX_VALUE;
        for (int v = 1; v <= k; v++) { // raise the 1 up to v, then copy it
            int copies = (k + v - 1) / v - 1;
            best = Math.min(best, (v - 1) + copies);
        }
        return best;
    }
}
