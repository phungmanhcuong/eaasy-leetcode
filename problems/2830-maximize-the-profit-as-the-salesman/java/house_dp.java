class Solution {
    public int maximizeTheProfit(int n, List<List<Integer>> offers) {
        List<List<int[]>> endingAt = new ArrayList<>(); // offers grouped by their last house
        for (int i = 0; i < n; i++) {
            endingAt.add(new ArrayList<>());
        }
        for (List<Integer> o : offers) {
            endingAt.get(o.get(1)).add(new int[] {o.get(0), o.get(2)});
        }
        int[] best = new int[n + 1]; // best[i]: most gold from houses 0..i-1
        for (int i = 1; i <= n; i++) {
            best[i] = best[i - 1]; // house i - 1 stays unsold
            for (int[] o : endingAt.get(i - 1)) {
                best[i] = Math.max(best[i], best[o[0]] + o[1]); // sell houses start..i-1 to this buyer
            }
        }
        return best[n];
    }
}
