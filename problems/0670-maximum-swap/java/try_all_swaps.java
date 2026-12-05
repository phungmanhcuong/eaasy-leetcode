class Solution {
    public int maximumSwap(int num) {
        char[] digits = Integer.toString(num).toCharArray();
        int best = num;
        for (int i = 0; i < digits.length; i++) {
            for (int j = i + 1; j < digits.length; j++) {
                char tmp = digits[i];
                digits[i] = digits[j];
                digits[j] = tmp;
                best = Math.max(best, Integer.parseInt(new String(digits)));
                digits[j] = digits[i]; // undo
                digits[i] = tmp;
            }
        }
        return best;
    }
}
