class Solution {
    public int minOperations(int[] nums) {
        int ops = 0; // also tells whether the current value is flipped (odd = flipped)
        for (int x : nums) {
            if ((x ^ (ops & 1)) == 0) { // the real value here is 0
                ops++; // flip from here to the end
            }
        }
        return ops;
    }
}
