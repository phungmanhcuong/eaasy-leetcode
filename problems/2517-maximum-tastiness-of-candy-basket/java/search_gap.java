class Solution {
    public int maximumTastiness(int[] price, int k) {
        int[] p = price.clone();
        Arrays.sort(p);
        int lo = 0;
        int hi = p[p.length - 1] - p[0];
        while (lo < hi) { // the largest gap that still lets us pick k candies
            int mid = lo + (hi - lo + 1) / 2;
            if (canPick(p, k, mid)) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return lo;
    }

    private boolean canPick(int[] p, int k, int gap) {
        int picked = 1;
        int last = p[0]; // start with the cheapest
        for (int x : p) {
            if (x - last >= gap) {
                picked++; // the next price far enough away
                last = x;
            }
        }
        return picked >= k;
    }
}
