class Solution {
    public int minWastedSpace(int[] packages, int[][] boxes) {
        int[] p = packages.clone();
        Arrays.sort(p);
        long packageTotal = 0;
        for (int x : p) {
            packageTotal += x;
        }
        long best = Long.MAX_VALUE;
        for (int[] supplier : boxes) {
            int[] b = supplier.clone();
            Arrays.sort(b);
            if (b[b.length - 1] < p[p.length - 1]) {
                continue; // the largest package fits in none of these boxes
            }
            long space = 0;
            int done = 0; // packages already placed
            for (int size : b) {
                int fit = upperBound(p, size); // packages of size <= this box
                space += (long) size * (fit - done); // each of the new ones gets one such box
                done = fit;
            }
            best = Math.min(best, space - packageTotal);
        }
        return best == Long.MAX_VALUE ? -1 : (int) (best % 1_000_000_007);
    }

    private int upperBound(int[] a, int value) { // first index with a[i] > value
        int lo = 0;
        int hi = a.length;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (a[mid] <= value) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }
}
