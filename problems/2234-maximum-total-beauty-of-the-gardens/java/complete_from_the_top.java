class Solution {
    public long maximumBeauty(int[] flowers, long newFlowers, int target, int full, int partial) {
        int n = flowers.length;
        long[] f = new long[n];
        for (int i = 0; i < n; i++) {
            f[i] = Math.min(flowers[i], target); // more than target never helps
        }
        Arrays.sort(f);
        long[] pre = new long[n + 1];
        for (int i = 0; i < n; i++) {
            pre[i + 1] = pre[i] + f[i];
        }
        int alreadyFull = 0;
        while (alreadyFull < n && f[n - 1 - alreadyFull] == target) {
            alreadyFull++;
        }
        if (alreadyFull == n) {
            return (long) n * full;
        }
        long best = 0;
        // gardens j..n-1 become (or already are) complete; gardens 0..j-1 stay incomplete
        for (int j = n - alreadyFull; j >= 0; j--) {
            long cost = (long) (n - j) * target - (pre[n] - pre[j]); // fill the top n - j gardens
            if (cost > newFlowers) {
                break; // filling more gardens only costs more
            }
            long left = newFlowers - cost;
            long score = (long) (n - j) * full;
            if (j > 0) {
                int lo = 1;
                int hi = j; // the largest k whose k smallest gardens can all be raised to f[k - 1]
                while (lo < hi) {
                    int mid = (lo + hi + 1) / 2;
                    if (f[mid - 1] * mid - pre[mid] <= left) {
                        lo = mid;
                    } else {
                        hi = mid - 1;
                    }
                }
                long minimum = Math.min(target - 1, (left + pre[lo]) / lo); // spread evenly over those k
                score += minimum * partial;
            }
            best = Math.max(best, score);
        }
        return best;
    }
}
