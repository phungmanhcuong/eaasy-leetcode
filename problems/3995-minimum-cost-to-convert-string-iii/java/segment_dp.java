class Solution {
    public int minCost(String source, String target, List<List<String>> rules, int[] costs) {
        int n = source.length();
        final long inf = Long.MAX_VALUE / 4;
        long[] best = new long[n + 1]; // cheapest way to make source[0 .. i - 1] equal target[0 .. i - 1]
        Arrays.fill(best, inf);
        best[0] = 0;
        for (int i = 0; i < n; i++) {
            if (best[i] == inf) {
                continue;
            }
            if (source.charAt(i) == target.charAt(i)) {
                best[i + 1] = Math.min(best[i + 1], best[i]); // leave this letter alone
            }
            for (int r = 0; r < rules.size(); r++) {
                String pat = rules.get(r).get(0);
                String rep = rules.get(r).get(1);
                int len = pat.length();
                if (i + len > n || !target.startsWith(rep, i)) {
                    continue;
                }
                int stars = 0;
                boolean fits = true;
                for (int j = 0; j < len && fits; j++) {
                    char p = pat.charAt(j);
                    if (p == '*') {
                        stars++;
                    } else {
                        fits = p == source.charAt(i + j); // the original letter must match
                    }
                }
                if (fits) {
                    best[i + len] = Math.min(best[i + len], best[i] + costs[r] + stars);
                }
            }
        }
        return best[n] == inf ? -1 : (int) best[n];
    }
}
