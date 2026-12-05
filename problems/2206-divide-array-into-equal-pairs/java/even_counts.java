class Solution {
    public boolean divideArray(int[] nums) {
        int[] count = new int[501];
        for (int x : nums) {
            count[x]++;
        }
        for (int c : count) {
            if (c % 2 == 1) {
                return false; // one copy would be left without a partner
            }
        }
        return true;
    }
}
