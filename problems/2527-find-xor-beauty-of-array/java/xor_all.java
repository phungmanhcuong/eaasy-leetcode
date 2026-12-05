class Solution {
    public int xorBeauty(int[] nums) {
        int x = 0;
        for (int v : nums) {
            x ^= v; // everything else cancels in pairs
        }
        return x;
    }
}
