class Solution {
    public int differenceOfSum(int[] nums) {
        int elements = 0;
        int digits = 0;
        for (int x : nums) {
            elements += x;
            for (int v = x; v > 0; v /= 10) {
                digits += v % 10;
            }
        }
        return Math.abs(elements - digits);
    }
}
