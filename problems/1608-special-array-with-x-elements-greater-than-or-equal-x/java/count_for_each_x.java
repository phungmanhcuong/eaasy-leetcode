class Solution {
    public int specialArray(int[] nums) {
        for (int x = 0; x <= nums.length; x++) { // x cannot be more than the number of elements
            int atLeast = 0;
            for (int v : nums) {
                if (v >= x) {
                    atLeast++;
                }
            }
            if (atLeast == x) {
                return x;
            }
        }
        return -1;
    }
}
