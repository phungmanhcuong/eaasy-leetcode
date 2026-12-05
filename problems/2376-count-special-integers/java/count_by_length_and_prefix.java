class Solution {
    public int countSpecialNumbers(int n) {
        String s = String.valueOf(n);
        int d = s.length();
        int total = 0;
        for (int len = 1; len < d; len++) { // all numbers with fewer digits
            total += 9 * arrange(9, len - 1); // first digit 1-9, then unused digits
        }
        boolean[] used = new boolean[10];
        for (int i = 0; i < d; i++) {
            int digit = s.charAt(i) - '0';
            for (int x = i == 0 ? 1 : 0; x < digit; x++) {
                if (!used[x]) {
                    total += arrange(9 - i, d - 1 - i); // x here, any unused digits after it
                }
            }
            if (used[digit]) {
                return total; // n's own prefix repeats a digit: nothing more fits
            }
            used[digit] = true;
        }
        return total + 1; // n itself has distinct digits
    }

    /** Ways to fill `slots` places with different digits chosen from `free` digits. */
    private int arrange(int free, int slots) {
        int ways = 1;
        for (int i = 0; i < slots; i++) {
            ways *= free - i;
        }
        return ways;
    }
}
