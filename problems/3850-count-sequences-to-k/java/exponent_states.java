class Solution {
    public int countSequences(int[] nums, long k) {
        int[] ka = new int[3]; // exponents of 2, 3, 5 in k
        int[] primes = {2, 3, 5};
        for (int p = 0; p < 3; p++) {
            while (k % primes[p] == 0) {
                k /= primes[p];
                ka[p]++;
            }
        }
        if (k != 1) {
            return 0; // k has a prime factor no number can make
        }
        final int A = 40;
        final int B = 20; // offsets: exponents stay within [-38, 38] for 2 and [-19, 19] for 3 and 5
        if (ka[0] > 38 || ka[1] > 19 || ka[2] > 19) {
            return 0;
        }
        int[][] vec = {{0, 0, 0}, {0, 0, 0}, {1, 0, 0}, {0, 1, 0}, {2, 0, 0}, {0, 0, 1}, {1, 1, 0}}; // exponents of 0..6
        long[][][] ways = new long[2 * A + 1][2 * B + 1][2 * B + 1];
        ways[A][B][B] = 1; // val = 1
        for (int x : nums) {
            long[][][] next = new long[2 * A + 1][2 * B + 1][2 * B + 1];
            int[] v = vec[x];
            for (int a = 0; a <= 2 * A; a++) {
                for (int b = 0; b <= 2 * B; b++) {
                    for (int c = 0; c <= 2 * B; c++) {
                        long w = ways[a][b][c];
                        if (w == 0) {
                            continue;
                        }
                        next[a][b][c] += w; // leave val unchanged
                        next[a + v[0]][b + v[1]][c + v[2]] += w; // multiply
                        next[a - v[0]][b - v[1]][c - v[2]] += w; // divide
                    }
                }
            }
            ways = next;
        }
        return (int) ways[A + ka[0]][B + ka[1]][B + ka[2]];
    }
}
