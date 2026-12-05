class Solution {
    public long maximumTripletValue(int[] nums) {
        long best = 0;
        long bestDiff = 0; // largest nums[i] - nums[j] with i < j, seen so far
        long biggest = 0; // largest nums[i] seen so far
        for (int x : nums) {
            best = Math.max(best, bestDiff * x); // x as nums[k]
            bestDiff = Math.max(bestDiff, biggest - x); // x as nums[j]
            biggest = Math.max(biggest, x); // x as nums[i]
        }
        return best;
    }
}
