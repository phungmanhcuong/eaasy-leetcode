class Solution {
    public int countWinningSequences(String s) {
        final long mod = 1_000_000_007;
        int n = s.length();
        String moves = "FWE";
        long[][] ways = new long[3][2 * n + 1]; // [Bob's last move][score difference + n]
        for (int i = 0; i < n; i++) {
            int alice = moves.indexOf(s.charAt(i));
            long[][] next = new long[3][2 * n + 1];
            for (int b = 0; b < 3; b++) { // Bob's move this round
                int delta = points(b, alice) - points(alice, b);
                if (i == 0) {
                    next[b][n + delta] = 1;
                    continue;
                }
                for (int last = 0; last < 3; last++) {
                    if (last == b) {
                        continue; // Bob never plays the same creature twice in a row
                    }
                    for (int d = 0; d <= 2 * n; d++) {
                        if (ways[last][d] != 0) {
                            next[b][d + delta] = (next[b][d + delta] + ways[last][d]) % mod;
                        }
                    }
                }
            }
            ways = next;
        }
        long total = 0;
        for (int b = 0; b < 3; b++) {
            for (int d = n + 1; d <= 2 * n; d++) { // Bob strictly ahead
                total = (total + ways[b][d]) % mod;
            }
        }
        return (int) total;
    }

    /** 1 if creature a beats creature b: F beats E, W beats F, E beats W. */
    private int points(int a, int b) {
        return (a == 0 && b == 2) || (a == 1 && b == 0) || (a == 2 && b == 1) ? 1 : 0;
    }
}
