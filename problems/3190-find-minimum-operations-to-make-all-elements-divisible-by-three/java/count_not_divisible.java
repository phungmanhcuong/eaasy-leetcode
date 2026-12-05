class Solution {
    public int minimumOperations(int[] nums) {
        int count = 0;
        for (int x : nums) {
            if (x % 3 != 0) {
                count++; // one step up or down reaches a multiple of 3
            }
        }
        return count;
    }
}
