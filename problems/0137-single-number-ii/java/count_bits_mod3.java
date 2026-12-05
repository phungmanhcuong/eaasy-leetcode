class Solution {
    public int singleNumber(int[] nums) {
        int res = 0;
        for (int bit = 0; bit < 32; bit++) {
            int count = 0;
            for (int x : nums) {
                count += (x >> bit) & 1;
            }
            if (count % 3 != 0) { // the triples contribute a multiple of 3; the rest is the single value's bit
                res |= 1 << bit;
            }
        }
        return res;
    }
}
