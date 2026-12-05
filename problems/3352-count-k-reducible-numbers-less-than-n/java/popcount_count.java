class Solution {
    public int countKReducibleNumbers(String s, int k) {
        final long mod = 1_000_000_007;
        int len = s.length();
        long[][] choose = new long[len + 1][len + 1];
        for (int i = 0; i <= len; i++) {
            choose[i][0] = 1;
            for (int j = 1; j <= i; j++) {
                choose[i][j] = (choose[i - 1][j - 1] + choose[i - 1][j]) % mod;
            }
        }
        int[] steps = new int[len + 1]; // steps[c]: operations to bring c down to 1
        for (int c = 2; c <= len; c++) {
            steps[c] = 1 + steps[Integer.bitCount(c)];
        }
        long[] below = new long[len + 1]; // below[c]: numbers smaller than n with exactly c ones
        int onesSoFar = 0;
        for (int i = 0; i < len; i++) {
            if (s.charAt(i) == '1') {
                int rest = len - i - 1; // put a 0 here: the remaining bits are free
                for (int c = onesSoFar; c <= onesSoFar + rest; c++) {
                    below[c] = (below[c] + choose[rest][c - onesSoFar]) % mod;
                }
                onesSoFar++;
            }
        }
        long total = 0;
        for (int c = 1; c <= len; c++) {
            if (steps[c] + 1 <= k) { // one operation to get to c, then steps[c] more
                total = (total + below[c]) % mod;
            }
        }
        return (int) total;
    }
}
