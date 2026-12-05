class Solution {
    public long countSubarrays(int[] nums, int minK, int maxK) {
        long total = 0;
        long run = 0; // in-range numbers in a row, ending here
        for (int x : nums) {
            run = x >= minK && x <= maxK ? run + 1 : 0;
            total += run; // good subarrays ending here
        }
        return total;
    }
}
