class Solution {
    public int maxScore(List<List<Integer>> grid) {
        int m = grid.size();
        List<List<Integer>> rowsWith = new ArrayList<>(); // value -> rows that contain it
        for (int v = 0; v <= 100; v++) {
            rowsWith.add(new ArrayList<>());
        }
        for (int i = 0; i < m; i++) {
            Set<Integer> mine = new HashSet<>(grid.get(i));
            for (int v : mine) {
                rowsWith.get(v).add(i);
            }
        }
        int[] best = new int[1 << m]; // best[mask]: top score using exactly the rows in mask
        Arrays.fill(best, -1);
        best[0] = 0;
        for (int v = 1; v <= 100; v++) { // each value is used at most once
            if (rowsWith.get(v).isEmpty()) {
                continue;
            }
            int[] next = best.clone(); // skipping v is always allowed
            for (int mask = 0; mask < (1 << m); mask++) {
                if (best[mask] < 0) {
                    continue;
                }
                for (int r : rowsWith.get(v)) {
                    if ((mask >> r & 1) == 0) { // take v from a free row
                        int nm = mask | 1 << r;
                        next[nm] = Math.max(next[nm], best[mask] + v);
                    }
                }
            }
            best = next;
        }
        int ans = 0;
        for (int b : best) {
            ans = Math.max(ans, b);
        }
        return ans;
    }
}
