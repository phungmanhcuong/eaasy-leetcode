class Solution {
    public int numberOfArithmeticSlices(int[] nums) {
        int total = 0;
        int endingHere = 0; // arithmetic slices that end at the current index
        for (int i = 2; i < nums.length; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                endingHere++; // every slice ending at i - 1 extends to i, plus the new slice of length 3
            } else {
                endingHere = 0;
            }
            total += endingHere;
        }
        return total;
    }
}
