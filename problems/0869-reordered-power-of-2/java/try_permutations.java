class Solution {
    public boolean reorderedPowerOf2(int n) {
        char[] digits = Integer.toString(n).toCharArray();
        Arrays.sort(digits);
        return search(digits, new boolean[digits.length], 0, 0);
    }

    private boolean search(char[] digits, boolean[] used, int placed, long value) {
        if (placed == digits.length) {
            return (value & (value - 1)) == 0; // a power of two has a single set bit
        }
        for (int i = 0; i < digits.length; i++) {
            if (used[i] || (i > 0 && digits[i] == digits[i - 1] && !used[i - 1])) {
                continue; // skip duplicates of the same arrangement
            }
            if (placed == 0 && digits[i] == '0') {
                continue; // no leading zero
            }
            used[i] = true;
            if (search(digits, used, placed + 1, value * 10 + (digits[i] - '0'))) {
                return true;
            }
            used[i] = false;
        }
        return false;
    }
}
