class Solution {
    private static final long MOD = 1_000_000_007L;

    public int countNumbers(String l, String r, int b) {
        int[] lb = toBase(l, b);
        long ans = count(toBase(r, b), b) - count(lb, b) + (nonDecreasing(lb) ? 1 : 0);
        return (int) (((ans % MOD) + MOD) % MOD);
    }

    /** Digits of the decimal string s in base b, most significant first. */
    private int[] toBase(String s, int b) {
        int[] num = new int[s.length()];
        for (int i = 0; i < num.length; i++) {
            num[i] = s.charAt(i) - '0';
        }
        List<Integer> out = new ArrayList<>();
        int start = 0;
        while (start < num.length) { // long division by b
            int rem = 0;
            for (int i = start; i < num.length; i++) {
                int cur = rem * 10 + num[i];
                num[i] = cur / b;
                rem = cur % b;
            }
            out.add(rem);
            while (start < num.length && num[start] == 0) {
                start++;
            }
        }
        int[] d = new int[out.size()];
        for (int i = 0; i < d.length; i++) {
            d[i] = out.get(d.length - 1 - i);
        }
        return d;
    }

    private boolean nonDecreasing(int[] d) {
        for (int i = 0; i + 1 < d.length; i++) {
            if (d[i] > d[i + 1]) {
                return false;
            }
        }
        return true;
    }

    /** Numbers from 0 to x (given in base b) whose digits never go down; leading zeros are fine. */
    private long count(int[] x, int b) {
        long[] free = new long[b]; // already below x: ways ending with each last digit
        int last = 0; // the last digit while still equal to x
        boolean onX = true;
        for (int d : x) {
            long[] next = new long[b];
            long run = 0;
            for (int e = 0; e < b; e++) {
                run = (run + free[e]) % MOD; // any earlier last digit <= e
                next[e] = run;
            }
            if (onX) {
                for (int e = last; e < d; e++) {
                    next[e] = (next[e] + 1) % MOD; // leave x here with a smaller digit
                }
                if (d >= last) {
                    last = d;
                } else {
                    onX = false; // x itself goes down here
                }
            }
            free = next;
        }
        long total = onX ? 1 : 0; // x itself
        for (long v : free) {
            total = (total + v) % MOD;
        }
        return total;
    }
}
