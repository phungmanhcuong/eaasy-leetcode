class Solution {
    public boolean[] subsequenceSumAfterCapping(int[] nums, int k) {
        int n = nums.length;
        int[] a = nums.clone();
        Arrays.sort(a);
        boolean[] reach = new boolean[k + 1]; // sums reachable with the numbers below the cap
        reach[0] = true;
        boolean[] res = new boolean[n];
        int p = 0; // a[0 .. p-1] are below the current cap
        for (int x = 1; x <= n; x++) {
            while (p < n && a[p] < x) { // this number is not capped any more
                int v = a[p++];
                for (int s = k; s >= v; s--) {
                    if (reach[s - v]) {
                        reach[s] = true;
                    }
                }
            }
            int capped = n - p; // these all count as x
            for (int j = 0; j <= capped && (long) j * x <= k; j++) {
                if (reach[k - j * x]) { // j copies of x plus some small numbers
                    res[x - 1] = true;
                    break;
                }
            }
        }
        return res;
    }
}
