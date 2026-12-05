class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int lo = 0;
        int hi = numbers.length - 1;
        while (lo < hi) {
            int sum = numbers[lo] + numbers[hi];
            if (sum == target) {
                return new int[] {lo + 1, hi + 1}; // the answer is 1-indexed
            }
            if (sum < target) {
                lo++; // numbers[lo] is too small for every remaining partner
            } else {
                hi--; // numbers[hi] is too large for every remaining partner
            }
        }
        return new int[0]; // not reached: exactly one solution exists
    }
}
