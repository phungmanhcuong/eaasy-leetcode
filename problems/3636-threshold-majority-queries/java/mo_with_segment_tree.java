class Solution {
    private int size;
    private int[] best; // best[node]: largest count in the node's value range
    private int[] who; // who[node]: smallest value rank having that count

    public int[] subarrayMajority(int[] nums, int[][] queries) {
        int n = nums.length;
        int[] sorted = Arrays.stream(nums).distinct().sorted().toArray();
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) {
            rank[i] = Arrays.binarySearch(sorted, nums[i]);
        }
        size = 1;
        while (size < sorted.length) {
            size *= 2;
        }
        best = new int[2 * size];
        who = new int[2 * size];
        for (int i = 0; i < size; i++) {
            who[size + i] = i;
        }
        for (int i = size - 1; i >= 1; i--) {
            who[i] = who[2 * i];
        }
        int block = Math.max(1, (int) Math.sqrt(n));
        Integer[] order = new Integer[queries.length];
        for (int i = 0; i < order.length; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> { // Mo's order: by block of l, then by r
            int ba = queries[a][0] / block;
            int bb = queries[b][0] / block;
            return ba != bb ? Integer.compare(ba, bb) : Integer.compare(queries[a][1], queries[b][1]);
        });
        int[] res = new int[queries.length];
        int curL = 0;
        int curR = -1; // the current range is nums[curL .. curR]
        for (int qi : order) {
            int l = queries[qi][0];
            int r = queries[qi][1];
            while (curR < r) {
                change(rank[++curR], 1);
            }
            while (curL > l) {
                change(rank[--curL], 1);
            }
            while (curR > r) {
                change(rank[curR--], -1);
            }
            while (curL < l) {
                change(rank[curL++], -1);
            }
            res[qi] = best[1] >= queries[qi][2] ? sorted[who[1]] : -1;
        }
        return res;
    }

    private void change(int r, int d) {
        int p = r + size;
        best[p] += d;
        for (p /= 2; p >= 1; p /= 2) {
            int a = 2 * p;
            int b = a + 1;
            if (best[a] >= best[b]) { // ties go to the smaller value
                best[p] = best[a];
                who[p] = who[a];
            } else {
                best[p] = best[b];
                who[p] = who[b];
            }
        }
    }
}
