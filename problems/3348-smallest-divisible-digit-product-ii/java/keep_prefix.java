class Solution {
    private static final int[] PRIMES = {2, 3, 5, 7};

    public String smallestNumber(String num, long t) {
        int[] need = new int[4]; // exponents of 2, 3, 5, 7 in t
        for (int p = 0; p < 4; p++) {
            while (t % PRIMES[p] == 0) {
                t /= PRIMES[p];
                need[p]++;
            }
        }
        if (t != 1) {
            return "-1"; // a digit product only has the primes 2, 3, 5, 7
        }
        int n = num.length();
        int zero = num.indexOf('0');
        int limit = zero == -1 ? n : zero; // only the part before the first 0 can be kept
        int[][] left = new int[limit + 1][]; // what is still missing after keeping num[0..i-1]
        left[0] = need.clone();
        for (int i = 0; i < limit; i++) {
            left[i + 1] = take(left[i], num.charAt(i) - '0');
        }
        if (zero == -1 && isZero(left[n])) {
            return num; // num itself already works
        }
        for (int i = Math.min(limit, n - 1); i >= 0; i--) { // the first digit we raise (longest prefix first)
            for (int d = num.charAt(i) - '0' + 1; d <= 9; d++) {
                String tail = fill(take(left[i], d));
                int room = n - i - 1;
                if (tail.length() <= room) {
                    return num.substring(0, i) + d + "1".repeat(room - tail.length()) + tail;
                }
            }
        }
        String tail = fill(need); // a longer number: 1s and then the needed digits
        return "1".repeat(Math.max(n + 1, tail.length()) - tail.length()) + tail;
    }

    /** What is still missing after using digit d. */
    private int[] take(int[] miss, int d) {
        int[] r = miss.clone();
        for (int p = 0; p < 4; p++) {
            int x = d;
            while (x % PRIMES[p] == 0 && x > 0) {
                x /= PRIMES[p];
                r[p] = Math.max(0, r[p] - 1);
            }
        }
        return r;
    }

    private boolean isZero(int[] miss) {
        return miss[0] == 0 && miss[1] == 0 && miss[2] == 0 && miss[3] == 0;
    }

    /** The fewest digits covering the missing primes, smallest arrangement first. */
    private String fill(int[] miss) {
        int two = miss[0];
        int three = miss[1];
        List<Integer> digits = new ArrayList<>();
        for (int i = 0; i < miss[2]; i++) {
            digits.add(5);
        }
        for (int i = 0; i < miss[3]; i++) {
            digits.add(7);
        }
        while (three >= 2) {
            digits.add(9);
            three -= 2;
        }
        while (two >= 3) {
            digits.add(8);
            two -= 3;
        }
        if (three == 1 && two >= 1) { // a 6 covers a 3 and a 2
            digits.add(6);
            two--;
            three = 0;
        }
        if (three == 1) {
            digits.add(3);
        }
        if (two == 2) {
            digits.add(4);
        } else if (two == 1) {
            digits.add(2);
        }
        Collections.sort(digits);
        StringBuilder sb = new StringBuilder();
        for (int d : digits) {
            sb.append(d);
        }
        return sb.toString();
    }
}
