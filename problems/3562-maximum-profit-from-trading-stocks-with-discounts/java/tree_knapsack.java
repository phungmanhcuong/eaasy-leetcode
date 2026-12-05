class Solution {
    private List<List<Integer>> kids;
    private int[] present;
    private int[] future;
    private int budget;

    public int maxProfit(int n, int[] present, int[] future, int[][] hierarchy, int budget) {
        this.present = present;
        this.future = future;
        this.budget = budget;
        kids = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            kids.add(new ArrayList<>());
        }
        for (int[] h : hierarchy) {
            kids.get(h[0]).add(h[1]);
        }
        return solve(1)[0][budget];
    }

    /** res[b][c]: best profit in v's team with at most c spent; b = 1 if v's boss bought. */
    private int[][] solve(int v) {
        int[] skip = new int[budget + 1]; // v does not buy: children see "boss did not buy"
        int[] take = new int[budget + 1]; // v buys: children see "boss bought"
        for (int c : kids.get(v)) {
            int[][] child = solve(c);
            skip = merge(skip, child[0]);
            take = merge(take, child[1]);
        }
        int[][] res = new int[2][budget + 1];
        for (int b = 0; b < 2; b++) {
            int cost = b == 1 ? present[v - 1] / 2 : present[v - 1]; // half price if the boss bought
            int gain = future[v - 1] - cost;
            for (int c = 0; c <= budget; c++) {
                res[b][c] = skip[c];
                if (c >= cost) {
                    res[b][c] = Math.max(res[b][c], take[c - cost] + gain);
                }
            }
        }
        return res;
    }

    /** Best profit from two independent groups sharing a budget. */
    private int[] merge(int[] a, int[] b) {
        int[] r = new int[budget + 1];
        for (int c = 0; c <= budget; c++) {
            for (int x = 0; x <= c; x++) {
                r[c] = Math.max(r[c], a[x] + b[c - x]);
            }
        }
        return r;
    }
}
