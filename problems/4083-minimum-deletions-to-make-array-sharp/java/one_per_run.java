class Solution {
    public int minDeletions(int[] nums) {
        int runs = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[i - 1]) {
                runs++; // a new run of equal numbers starts
            }
        }
        return nums.length - runs; // keep one number per run
    }
}
