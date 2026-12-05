class Solution {
    public long minimumCost(String source, String target, String[] original, String[] changed, int[] cost) {
        final long inf = Long.MAX_VALUE / 4;
        Map<String, Integer> id = new HashMap<>(); // each distinct rule string gets a number
        for (int i = 0; i < original.length; i++) {
            id.putIfAbsent(original[i], id.size());
            id.putIfAbsent(changed[i], id.size());
        }
        int s = id.size();
        long[][] d = new long[s][s]; // cheapest way to turn string i into string j
        for (int i = 0; i < s; i++) {
            Arrays.fill(d[i], inf);
            d[i][i] = 0;
        }
        for (int i = 0; i < cost.length; i++) {
            int a = id.get(original[i]);
            int b = id.get(changed[i]);
            d[a][b] = Math.min(d[a][b], cost[i]);
        }
        for (int k = 0; k < s; k++) {
            for (int i = 0; i < s; i++) {
                if (d[i][k] >= inf) {
                    continue;
                }
                for (int j = 0; j < s; j++) {
                    d[i][j] = Math.min(d[i][j], d[i][k] + d[k][j]);
                }
            }
        }
        Set<Integer> lengths = new TreeSet<>();
        for (String o : original) {
            lengths.add(o.length());
        }
        int n = source.length();
        long[] best = new long[n + 1]; // best[i]: cheapest cost for the first i letters
        Arrays.fill(best, inf);
        best[0] = 0;
        for (int i = 0; i < n; i++) {
            if (best[i] >= inf) {
                continue;
            }
            if (source.charAt(i) == target.charAt(i)) {
                best[i + 1] = Math.min(best[i + 1], best[i]); // this letter already matches
            }
            for (int len : lengths) { // convert the piece source[i..i+len-1]
                if (i + len > n) {
                    break;
                }
                Integer a = id.get(source.substring(i, i + len));
                Integer b = id.get(target.substring(i, i + len));
                if (a != null && b != null && d[a][b] < inf) {
                    best[i + len] = Math.min(best[i + len], best[i] + d[a][b]);
                }
            }
        }
        return best[n] >= inf ? -1 : best[n];
    }
}
