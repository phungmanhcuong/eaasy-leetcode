class Solution {
    public int[] minBitwiseArray(List<Integer> nums) {
        int[] res = new int[nums.size()];
        for (int i = 0; i < nums.size(); i++) {
            int x = nums.get(i);
            if (x % 2 == 0) {
                res[i] = -1; // a | (a + 1) is always odd
                continue;
            }
            int t = 0; // length of the block of trailing 1s
            while ((x >> t & 1) == 1) {
                t++;
            }
            res[i] = x - (1 << (t - 1)); // clear the top bit of that block
        }
        return res;
    }
}
