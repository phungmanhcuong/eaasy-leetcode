class Solution {
    public long minimumMoney(int[][] transactions) {
        long totalLoss = 0;
        long extra = 0; // the most you might still need on top of all losses
        for (int[] t : transactions) {
            int cost = t[0];
            int cashback = t[1];
            if (cost > cashback) {
                totalLoss += cost - cashback;
                extra = Math.max(extra, cashback); // done last among the losses: its loss is already counted
            } else {
                extra = Math.max(extra, cost); // a gain done after every loss still needs its full cost
            }
        }
        return totalLoss + extra;
    }
}
