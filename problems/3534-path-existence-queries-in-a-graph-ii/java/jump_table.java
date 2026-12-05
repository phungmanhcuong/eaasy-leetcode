class Solution {
    public int[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> Integer.compare(nums[a], nums[b]));
        int[] pos = new int[n]; // where each node sits in sorted order
        int[] val = new int[n];
        for (int i = 0; i < n; i++) {
            pos[order[i]] = i;
            val[i] = nums[order[i]];
        }
        int levels = 1;
        while ((1 << levels) < n) {
            levels++;
        }
        int[][] up = new int[levels + 1][n]; // up[j][i]: furthest place after 2^j steps
        for (int i = 0, j = 0; i < n; i++) {
            j = Math.max(j, i);
            while (j + 1 < n && val[j + 1] - val[i] <= maxDiff) {
                j++;
            }
            up[0][i] = j; // the furthest node one step can reach
        }
        for (int lv = 1; lv <= levels; lv++) {
            for (int i = 0; i < n; i++) {
                up[lv][i] = up[lv - 1][up[lv - 1][i]];
            }
        }
        int[] res = new int[queries.length];
        for (int t = 0; t < queries.length; t++) {
            int a = pos[queries[t][0]];
            int b = pos[queries[t][1]];
            if (queries[t][0] == queries[t][1]) {
                res[t] = 0;
                continue;
            }
            if (a > b) {
                int tmp = a;
                a = b;
                b = tmp;
            }
            if (up[levels][a] < b) {
                res[t] = -1; // even endless steps cannot reach it
                continue;
            }
            int steps = 0;
            for (int lv = levels; lv >= 0; lv--) {
                if (up[lv][a] < b) { // still short: take these 2^lv steps
                    a = up[lv][a];
                    steps += 1 << lv;
                }
            }
            res[t] = steps + 1; // one more step lands on b
        }
        return res;
    }
}
