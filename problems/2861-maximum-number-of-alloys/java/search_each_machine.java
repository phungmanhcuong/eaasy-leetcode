class Solution {
    public int maxNumberOfAlloys(int n, int k, int budget, List<List<Integer>> composition, List<Integer> stock,
                                 List<Integer> cost) {
        int best = 0;
        for (List<Integer> need : composition) { // one machine makes all alloys
            long lo = 0;
            long hi = 300_000_000L; // more than budget + stock allows
            while (lo < hi) {
                long mid = (lo + hi + 1) / 2;
                long spend = 0;
                for (int i = 0; i < n && spend <= budget; i++) {
                    long missing = Math.max(0, mid * need.get(i) - stock.get(i)); // metal we must buy
                    spend += missing * cost.get(i);
                }
                if (spend <= budget) {
                    lo = mid; // mid alloys are affordable
                } else {
                    hi = mid - 1;
                }
            }
            best = (int) Math.max(best, lo);
        }
        return best;
    }
}
