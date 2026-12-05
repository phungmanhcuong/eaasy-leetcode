class Solution {
    public int[] platesBetweenCandles(String s, int[][] queries) {
        int n = s.length();
        int[] plates = new int[n + 1]; // plates[i]: plates among the first i characters
        int[] leftCandle = new int[n]; // nearest candle at or before i, or -1
        int[] rightCandle = new int[n]; // nearest candle at or after i, or n
        for (int i = 0, last = -1; i < n; i++) {
            plates[i + 1] = plates[i] + (s.charAt(i) == '*' ? 1 : 0);
            if (s.charAt(i) == '|') {
                last = i;
            }
            leftCandle[i] = last;
        }
        for (int i = n - 1, next = n; i >= 0; i--) {
            if (s.charAt(i) == '|') {
                next = i;
            }
            rightCandle[i] = next;
        }
        int[] res = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int a = rightCandle[queries[q][0]]; // the first candle inside the range
            int b = leftCandle[queries[q][1]]; // the last candle inside the range
            res[q] = a < b ? plates[b] - plates[a] : 0;
        }
        return res;
    }
}
