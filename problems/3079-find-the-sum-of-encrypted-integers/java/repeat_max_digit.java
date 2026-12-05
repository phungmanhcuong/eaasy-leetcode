class Solution {
    public int sumOfEncryptedInt(int[] nums) {
        int total = 0;
        for (int x : nums) {
            int top = 0;
            int ones = 0; // 1, 11, 111, ... with as many digits as x
            for (int v = x; v > 0; v /= 10) {
                top = Math.max(top, v % 10);
                ones = ones * 10 + 1;
            }
            total += top * ones; // the largest digit in every place
        }
        return total;
    }
}
