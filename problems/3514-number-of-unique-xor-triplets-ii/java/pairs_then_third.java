class Solution {
    public int uniqueXorTriplets(int[] nums) {
        boolean[] pair = new boolean[2048]; // values of nums[i] ^ nums[j] (i may equal j)
        for (int i = 0; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {
                pair[nums[i] ^ nums[j]] = true;
            }
        }
        boolean[] triple = new boolean[2048];
        for (int p = 0; p < 2048; p++) {
            if (pair[p]) {
                for (int x : nums) {
                    triple[p ^ x] = true; // add the third number
                }
            }
        }
        int count = 0;
        for (boolean b : triple) {
            if (b) {
                count++;
            }
        }
        return count;
    }
}
