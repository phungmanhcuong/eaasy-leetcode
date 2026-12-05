class Solution {
    public int singleNonDuplicate(int[] nums) {
        int x = 0;
        for (int v : nums) {
            x ^= v; // equal values cancel
        }
        return x;
    }
}
