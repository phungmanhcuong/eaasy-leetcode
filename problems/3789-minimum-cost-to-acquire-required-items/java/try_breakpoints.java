class Solution {
    public long minimumCost(int cost1, int cost2, int costBoth, int need1, int need2) {
        long best = Long.MAX_VALUE;
        for (long x : new long[] {0, Math.min(need1, need2), Math.max(need1, need2)}) { // how many "both" items
            long cost = x * costBoth + Math.max(0, need1 - x) * cost1 + Math.max(0, need2 - x) * cost2;
            best = Math.min(best, cost);
        }
        return best;
    }
}
