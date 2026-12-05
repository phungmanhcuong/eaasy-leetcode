class Solution {
    public int countNumbersWithUniqueDigits(int n) {
        int count = 1; // the number 0
        for (int first = 1; first <= 9; first++) { // no leading zero
            count += extend(1, 1 << first, n);
        }
        return n == 0 ? 1 : count;
    }

    /** Counts the numbers that start with the digits chosen so far (the prefix itself included). */
    private int extend(int length, int used, int n) {
        int count = 1; // the prefix is a number with unique digits
        if (length == n) {
            return count;
        }
        for (int d = 0; d <= 9; d++) {
            if ((used >> d & 1) == 0) {
                count += extend(length + 1, used | 1 << d, n);
            }
        }
        return count;
    }
}
