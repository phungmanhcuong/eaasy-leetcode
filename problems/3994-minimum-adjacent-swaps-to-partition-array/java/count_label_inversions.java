class Solution {
    public int minAdjacentSwaps(int[] nums, int a, int b) {
        final long mod = 1_000_000_007L;
        long seenMiddle = 0;
        long seenHigh = 0;
        long swaps = 0;
        for (int x : nums) {
            if (x < a) {
                swaps += seenMiddle + seenHigh; // every earlier middle or high number must pass it
            } else if (x <= b) {
                swaps += seenHigh;
                seenMiddle++;
            } else {
                seenHigh++;
            }
        }
        return (int) (swaps % mod);
    }
}
