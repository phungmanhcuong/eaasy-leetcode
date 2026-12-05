class Solution {
    public int countSpecialSubsequences(int[] nums) {
        final long mod = 1_000_000_007;
        long zeros = 0; // subsequences of the form 0+
        long ones = 0; // 0+1+
        long twos = 0; // 0+1+2+
        for (int x : nums) {
            if (x == 0) {
                zeros = (2 * zeros + 1) % mod; // add this 0 to any of them, or start a new one
            } else if (x == 1) {
                ones = (2 * ones + zeros) % mod; // add to a 0+1+ one, or finish a 0+ one
            } else {
                twos = (2 * twos + ones) % mod;
            }
        }
        return (int) twos;
    }
}
