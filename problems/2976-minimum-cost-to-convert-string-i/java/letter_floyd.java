class Solution {
    public long minimumCost(String source, String target, char[] original, char[] changed, int[] cost) {
        final long inf = Long.MAX_VALUE / 4;
        long[][] d = new long[26][26]; // cheapest way to turn letter i into letter j
        for (int i = 0; i < 26; i++) {
            Arrays.fill(d[i], inf);
            d[i][i] = 0;
        }
        for (int i = 0; i < cost.length; i++) {
            int a = original[i] - 'a';
            int b = changed[i] - 'a';
            d[a][b] = Math.min(d[a][b], cost[i]);
        }
        for (int k = 0; k < 26; k++) { // allow going through letter k
            for (int i = 0; i < 26; i++) {
                for (int j = 0; j < 26; j++) {
                    d[i][j] = Math.min(d[i][j], d[i][k] + d[k][j]);
                }
            }
        }
        long total = 0;
        for (int i = 0; i < source.length(); i++) {
            long c = d[source.charAt(i) - 'a'][target.charAt(i) - 'a'];
            if (c >= inf) {
                return -1; // this letter can never become the target letter
            }
            total += c;
        }
        return total;
    }
}
