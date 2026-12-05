class Solution {
    public int minKBitFlips(int[] nums, int k) {
        int n = nums.length;
        boolean[] startsHere = new boolean[n]; // a flip of length k starts at this index
        int active = 0; // parity of the number of flips covering the current index
        int flips = 0;
        for (int i = 0; i < n; i++) {
            if (i >= k && startsHere[i - k]) {
                active ^= 1; // that flip no longer reaches index i
            }
            if ((nums[i] ^ active) == 0) { // the bit is 0 right now: only a flip starting here can fix it
                if (i + k > n) {
                    return -1;
                }
                startsHere[i] = true;
                active ^= 1;
                flips++;
            }
        }
        return flips;
    }
}
