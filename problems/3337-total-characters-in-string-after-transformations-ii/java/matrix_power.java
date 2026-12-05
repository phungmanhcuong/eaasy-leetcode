class Solution {
    private static final long MOD = 1_000_000_007;

    public int lengthAfterTransformations(String s, int t, List<Integer> nums) {
        long[][] step = new long[26][26]; // step[c][d]: how many d's one c becomes
        for (int c = 0; c < 26; c++) {
            for (int k = 1; k <= nums.get(c); k++) {
                step[c][(c + k) % 26]++;
            }
        }
        long[][] power = identity();
        for (long e = t; e > 0; e >>= 1) { // fast squaring: step^t
            if ((e & 1) == 1) {
                power = multiply(power, step);
            }
            step = multiply(step, step);
        }
        long[] count = new long[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        long total = 0;
        for (int c = 0; c < 26; c++) {
            for (int d = 0; d < 26; d++) {
                total = (total + count[c] * power[c][d]) % MOD; // what each starting letter becomes
            }
        }
        return (int) total;
    }

    private long[][] identity() {
        long[][] id = new long[26][26];
        for (int i = 0; i < 26; i++) {
            id[i][i] = 1;
        }
        return id;
    }

    private long[][] multiply(long[][] a, long[][] b) {
        long[][] c = new long[26][26];
        for (int i = 0; i < 26; i++) {
            for (int k = 0; k < 26; k++) {
                if (a[i][k] == 0) {
                    continue;
                }
                for (int j = 0; j < 26; j++) {
                    c[i][j] = (c[i][j] + a[i][k] * b[k][j]) % MOD;
                }
            }
        }
        return c;
    }
}
