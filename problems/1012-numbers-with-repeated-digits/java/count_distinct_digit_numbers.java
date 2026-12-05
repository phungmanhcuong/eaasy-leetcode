class Solution {
    public int numDupDigitsAtMostN(int n) {
        char[] digits = Integer.toString(n + 1).toCharArray(); // count numbers strictly below n + 1
        int len = digits.length;
        int distinct = 0; // positive numbers <= n whose digits are all different
        for (int l = 1; l < len; l++) {
            distinct += 9 * permutations(9, l - 1); // shorter numbers: 9 choices for the first digit
        }
        boolean[] used = new boolean[10];
        for (int i = 0; i < len; i++) {
            int d = digits[i] - '0';
            for (int smaller = i == 0 ? 1 : 0; smaller < d; smaller++) {
                if (!used[smaller]) {
                    // prefix equal to n's, a smaller digit here, the rest filled with unused digits
                    distinct += permutations(9 - i, len - i - 1);
                }
            }
            if (used[d]) {
                break; // n's own prefix already repeats a digit
            }
            used[d] = true;
        }
        return n - distinct;
    }

    /** Ordered selections of k out of m items: m * (m - 1) * ... */
    private int permutations(int m, int k) {
        int res = 1;
        for (int i = 0; i < k; i++) {
            res *= m - i;
        }
        return res;
    }
}
