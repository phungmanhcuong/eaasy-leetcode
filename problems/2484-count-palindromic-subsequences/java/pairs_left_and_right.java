class Solution {
    public int countPalindromes(String s) {
        final long mod = 1_000_000_007;
        int n = s.length();
        long[][] rightPairs = new long[10][10]; // pairs (a, b) at positions j < k after the middle
        long[] rightCount = new long[10];
        for (int i = n - 1; i >= 0; i--) {
            int d = s.charAt(i) - '0';
            for (int b = 0; b < 10; b++) {
                rightPairs[d][b] += rightCount[b]; // d followed later by b
            }
            rightCount[d]++;
        }
        long[][] leftPairs = new long[10][10]; // pairs (a, b) at positions before the middle
        long[] leftCount = new long[10];
        long total = 0;
        for (int i = 0; i < n; i++) {
            int d = s.charAt(i) - '0';
            rightCount[d]--; // position i is no longer to the right
            for (int b = 0; b < 10; b++) {
                rightPairs[d][b] -= rightCount[b];
            }
            for (int a = 0; a < 10; a++) {
                for (int b = 0; b < 10; b++) {
                    // "a b [middle] b a": a then b on the left, b then a on the right
                    total = (total + leftPairs[a][b] % mod * (rightPairs[b][a] % mod)) % mod;
                }
            }
            for (int a = 0; a < 10; a++) {
                leftPairs[a][d] += leftCount[a]; // a earlier, then d
            }
            leftCount[d]++;
        }
        return (int) total;
    }
}
