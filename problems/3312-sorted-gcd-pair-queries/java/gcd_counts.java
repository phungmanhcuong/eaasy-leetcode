class Solution {
    public int[] gcdValues(int[] nums, long[] queries) {
        int max = 0;
        for (int x : nums) {
            max = Math.max(max, x);
        }
        int[] have = new int[max + 1];
        for (int x : nums) {
            have[x]++;
        }
        long[] exact = new long[max + 1]; // pairs whose gcd is exactly g
        for (int g = max; g >= 1; g--) {
            long multiples = 0;
            for (int v = g; v <= max; v += g) {
                multiples += have[v];
            }
            exact[g] = multiples * (multiples - 1) / 2; // both numbers are multiples of g
            for (int v = 2 * g; v <= max; v += g) {
                exact[g] -= exact[v]; // those have a bigger gcd
            }
        }
        long[] pre = new long[max + 1]; // pre[g]: pairs with gcd at most g
        for (int g = 1; g <= max; g++) {
            pre[g] = pre[g - 1] + exact[g];
        }
        int[] res = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int lo = 1;
            int hi = max;
            while (lo < hi) { // the first g whose count passes the query position
                int mid = (lo + hi) / 2;
                if (pre[mid] > queries[i]) {
                    hi = mid;
                } else {
                    lo = mid + 1;
                }
            }
            res[i] = lo;
        }
        return res;
    }
}
