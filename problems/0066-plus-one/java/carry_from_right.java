class Solution {
    public int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++; // no carry leaves this digit: done
                return digits;
            }
            digits[i] = 0; // 9 + 1: write 0 and carry on
        }
        int[] res = new int[digits.length + 1]; // all digits were 9: the result is 1 followed by zeros
        res[0] = 1;
        return res;
    }
}
