class Solution {
    public int singleNumber(int[] nums) {
        int ones = 0; // bit set: this position has been seen 1 time (modulo 3)
        int twos = 0; // bit set: this position has been seen 2 times (modulo 3)
        for (int x : nums) {
            ones = (ones ^ x) & ~twos; // 0 -> 1 on a set bit, unless the position is in state "2"
            twos = (twos ^ x) & ~ones; // 1 -> 2, and 2 -> 0
        }
        return ones;
    }
}
