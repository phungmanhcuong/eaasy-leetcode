class Solution {
    private static final long MOD = 1_000_000_007L;

    public int maxValue(int[] nums1, int[] nums0) {
        int n = nums1.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> {
            boolean onesA = nums0[a] == 0;
            boolean onesB = nums0[b] == 0;
            if (onesA != onesB) {
                return onesA ? -1 : 1; // all-ones segments first
            }
            if (nums1[a] != nums1[b]) {
                return Integer.compare(nums1[b], nums1[a]); // more ones first
            }
            return Integer.compare(nums0[a], nums0[b]); // then fewer zeros
        });
        long value = 0;
        for (int i : order) {
            long p = pow(2, nums1[i]);
            value = (value * p + p - 1) % MOD; // append nums1[i] ones
            value = value * pow(2, nums0[i]) % MOD; // append nums0[i] zeros
        }
        return (int) value;
    }

    private long pow(long b, long e) {
        long r = 1;
        b %= MOD;
        while (e > 0) {
            if ((e & 1) == 1) {
                r = r * b % MOD;
            }
            b = b * b % MOD;
            e >>= 1;
        }
        return r;
    }
}
