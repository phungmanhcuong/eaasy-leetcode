class Solution {
    public int connectTwoGroups(List<List<Integer>> cost) {
        int m = cost.size();
        int n = cost.get(0).size();
        int[] cheapest = new int[n]; // the cheapest edge of each group-2 point
        Arrays.fill(cheapest, Integer.MAX_VALUE);
        for (List<Integer> row : cost) {
            for (int j = 0; j < n; j++) {
                cheapest[j] = Math.min(cheapest[j], row.get(j));
            }
        }
        final int none = Integer.MAX_VALUE / 2;
        int[] best = new int[1 << n]; // best[mask]: group-1 points so far, covering exactly `mask` in group 2
        Arrays.fill(best, none);
        best[0] = 0;
        for (int i = 0; i < m; i++) {
            int[] next = new int[1 << n];
            Arrays.fill(next, none);
            for (int mask = 0; mask < (1 << n); mask++) {
                if (best[mask] == none) {
                    continue;
                }
                for (int j = 0; j < n; j++) { // point i takes one edge, to j
                    int nm = mask | (1 << j);
                    next[nm] = Math.min(next[nm], best[mask] + cost.get(i).get(j));
                }
            }
            best = next;
        }
        int answer = none;
        for (int mask = 0; mask < (1 << n); mask++) {
            if (best[mask] == none) {
                continue;
            }
            int extra = 0;
            for (int j = 0; j < n; j++) {
                if ((mask >> j & 1) == 0) {
                    extra += cheapest[j]; // an uncovered group-2 point uses its own cheapest edge
                }
            }
            answer = Math.min(answer, best[mask] + extra);
        }
        return answer;
    }
}
