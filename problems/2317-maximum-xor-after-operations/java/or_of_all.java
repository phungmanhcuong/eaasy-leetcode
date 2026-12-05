class Solution {
    public int maximumXOR(int[] nums) {
        int all = 0;
        for (int x : nums) {
            all |= x; // each bit present anywhere can be kept in exactly one number
        }
        return all;
    }
}
