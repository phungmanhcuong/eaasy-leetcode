class Solution {
    public int countDominantElements(int[] nums) {
        int n = nums.length;
        int count = 0;
        for (int i = 0; i < n; i++) {
            int sum = 0;
            int k = 0; // how many neighbours there are
            if (i > 0) {
                sum += nums[i - 1];
                k++;
            }
            if (i + 1 < n) {
                sum += nums[i + 1];
                k++;
            }
            if (k == 0 || nums[i] * k >= sum) { // at least the average, without fractions
                count++;
            }
        }
        return count;
    }
}
