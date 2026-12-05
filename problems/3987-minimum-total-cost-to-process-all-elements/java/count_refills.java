class Solution {
    public int minimumCost(int[] nums, int k) {
        final long mod = 1_000_000_007L;
        long have = k;
        long refills = 0;
        for (int x : nums) {
            if (have < x) {
                long need = (x - have + k - 1) / k; // just enough refills to cover x
                refills += need;
                have += need * k;
            }
            have -= x;
        }
        long t = refills % mod;
        long inv2 = (mod + 1) / 2;
        return (int) (t * ((refills + 1) % mod) % mod * inv2 % mod); // 1 + 2 + ... + refills
    }
}
