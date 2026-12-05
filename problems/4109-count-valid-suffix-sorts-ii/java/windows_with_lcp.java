class Solution {
    public int[] countSuffix(int[] nums, int[] target) {
        int n = nums.length;
        int m = target.length;
        // Z-function on nums + [-1] + target: common prefix of nums and target[k ..]
        int[] s = new int[n + 1 + m];
        for (int i = 0; i < n; i++) {
            s[i] = nums[i];
        }
        s[n] = -1;
        for (int i = 0; i < m; i++) {
            s[n + 1 + i] = target[i];
        }
        int[] z = new int[s.length];
        for (int i = 1, l = 0, r = 0; i < s.length; i++) {
            if (i < r) {
                z[i] = Math.min(r - i, z[i - l]);
            }
            while (i + z[i] < s.length && s[z[i]] == s[i + z[i]]) {
                z[i]++;
            }
            if (i + z[i] > r) {
                l = i;
                r = i + z[i];
            }
        }
        int[] runStart = new int[m]; // where the non-increasing run ending at e starts
        for (int e = 0; e < m; e++) {
            runStart[e] = e > 0 && target[e - 1] >= target[e] ? runStart[e - 1] : e;
        }
        int[] diff = new int[100_001]; // count in nums minus count in the window
        int unequal = 0;
        for (int x : nums) {
            unequal += change(diff, x, 1);
        }
        int[] ans = new int[m - n + 1];
        for (int e = 0; e < m; e++) {
            unequal += change(diff, target[e], -1); // target[e] joins the window
            if (e >= n) {
                unequal += change(diff, target[e - n], 1); // target[e - n] leaves it
            }
            int k = e - n + 1; // the window is target[k .. e]
            if (k < 0 || unequal != 0) {
                continue; // not the same numbers
            }
            int lcp = Math.min(z[n + 1 + k], n);
            int from = Math.max(runStart[e], k) - k; // the sorted part must be non-increasing
            int to = Math.min(lcp, n - 1); // the part before i must match nums
            ans[k] = Math.max(0, to - from + 1);
        }
        return ans;
    }

    private int change(int[] diff, int v, int d) {
        boolean before = diff[v] != 0;
        diff[v] += d;
        return (diff[v] != 0 ? 1 : 0) - (before ? 1 : 0);
    }
}
