class Solution {
    public int countDigitOccurrences(int[] nums, int digit) {
        int count = 0;
        for (int x : nums) {
            for (; x > 0; x /= 10) { // numbers are at least 1, so no lone "0" to worry about
                if (x % 10 == digit) {
                    count++;
                }
            }
        }
        return count;
    }
}
