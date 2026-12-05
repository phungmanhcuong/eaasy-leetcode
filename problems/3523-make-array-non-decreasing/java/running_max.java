class Solution {
    public int maximumPossibleSize(int[] nums) {
        int count = 0;
        int top = 0; // the largest number so far
        for (int x : nums) {
            if (x >= top) { // it can start a new block
                count++;
                top = x;
            }
        }
        return count;
    }
}
