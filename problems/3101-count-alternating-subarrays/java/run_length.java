class Solution {
    public long countAlternatingSubarrays(int[] nums) {
        long total = 0;
        long run = 0; // length of the alternating run ending here
        for (int i = 0; i < nums.length; i++) {
            run = i > 0 && nums[i] != nums[i - 1] ? run + 1 : 1;
            total += run; // one subarray for each start inside the run
        }
        return total;
    }
}
