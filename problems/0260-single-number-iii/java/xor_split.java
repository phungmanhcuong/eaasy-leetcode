class Solution {
    public int[] singleNumber(int[] nums) {
        int xor = 0;
        for (int x : nums) {
            xor ^= x; // the pairs cancel: xor = a ^ b for the two singles a and b
        }
        int bit = xor & -xor; // one bit in which a and b differ (the lowest); works for the sign bit too
        int a = 0;
        int b = 0;
        for (int x : nums) {
            if ((x & bit) == 0) {
                a ^= x; // the group without that bit: one single and some pairs
            } else {
                b ^= x; // the group with that bit: the other single and the remaining pairs
            }
        }
        return new int[] {a, b};
    }
}
