class Solution {
    private int[][] table; // table[j][i]: gcd of nums[i .. i + 2^j - 1]

    public int minStable(int[] nums, int maxC) {
        int n = nums.length;
        int levels = 1;
        while ((1 << levels) <= n) {
            levels++;
        }
        table = new int[levels][];
        table[0] = nums.clone();
        for (int j = 1; j < levels; j++) {
            table[j] = new int[n - (1 << j) + 1];
            for (int i = 0; i < table[j].length; i++) {
                table[j][i] = gcd(table[j - 1][i], table[j - 1][i + (1 << (j - 1))]);
            }
        }
        int lo = 0;
        int hi = n;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (changesNeeded(nums, mid) <= maxC) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    /** Changes so that no stretch of more than len numbers shares a factor. */
    private int changesNeeded(int[] nums, int len) {
        int changes = 0;
        int lastChange = -1;
        for (int i = len; i < nums.length; i++) {
            int start = i - len; // window of len + 1 numbers ending at i
            if (start > lastChange && query(start, i) >= 2) {
                changes++; // break it at i
                lastChange = i;
            }
        }
        return changes;
    }

    private int query(int l, int r) {
        int j = 31 - Integer.numberOfLeadingZeros(r - l + 1);
        return gcd(table[j][l], table[j][r - (1 << j) + 1]);
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
