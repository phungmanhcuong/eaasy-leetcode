class Solution {
    private static final int[][] SMALL = new int[5][5]; // C(a, b) mod 5 for a, b < 5

    static {
        for (int a = 0; a < 5; a++) {
            SMALL[a][0] = 1;
            for (int b = 1; b <= a; b++) {
                SMALL[a][b] = (SMALL[a - 1][b - 1] + (b <= a - 1 ? SMALL[a - 1][b] : 0)) % 5;
            }
        }
    }

    public boolean hasSameDigits(String s) {
        int n = s.length();
        int top = n - 2; // rounds until two digits are left
        int first = 0;
        int second = 0;
        for (int i = 0; i <= top; i++) {
            int c = binomMod10(top, i);
            first = (first + c * (s.charAt(i) - '0')) % 10;
            second = (second + c * (s.charAt(i + 1) - '0')) % 10;
        }
        return first == second;
    }

    private int binomMod10(int n, int k) {
        int mod2 = (k & n) == k ? 1 : 0; // Lucas mod 2: every bit of k is also in n
        int mod5 = 1;
        while (n > 0 || k > 0) { // Lucas mod 5: multiply digit by digit in base 5
            int a = n % 5;
            int b = k % 5;
            if (b > a) {
                mod5 = 0;
                break;
            }
            mod5 = mod5 * SMALL[a][b] % 5;
            n /= 5;
            k /= 5;
        }
        return mod5 % 2 == mod2 ? mod5 : mod5 + 5; // the number 0..9 with these two remainders
    }
}
