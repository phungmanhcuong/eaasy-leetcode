class Solution {
    public int[] maximumWeight(List<List<Integer>> intervals) {
        int n = intervals.size();
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> Integer.compare(intervals.get(a).get(0), intervals.get(b).get(0)));
        int[] starts = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = intervals.get(order[i]).get(0);
        }
        long[][] weight = new long[n + 1][5]; // weight[i][t]: best total from position i on, at most t picks
        int[][][] picks = new int[n + 1][5][]; // the sorted original indexes of that choice
        for (int t = 0; t <= 4; t++) {
            picks[n][t] = new int[0];
        }
        for (int i = n - 1; i >= 0; i--) {
            List<Integer> iv = intervals.get(order[i]);
            int next = firstStartAfter(starts, iv.get(1)); // touching ends count as overlapping
            picks[i][0] = new int[0];
            for (int t = 1; t <= 4; t++) {
                long w = weight[next][t - 1] + iv.get(2);
                int[] p = withIndex(picks[next][t - 1], order[i]);
                weight[i][t] = weight[i + 1][t]; // skip interval i
                picks[i][t] = picks[i + 1][t];
                if (w > weight[i][t] || (w == weight[i][t] && Arrays.compare(p, picks[i][t]) < 0)) {
                    weight[i][t] = w; // take interval i
                    picks[i][t] = p;
                }
            }
        }
        return picks[0][4];
    }

    private int firstStartAfter(int[] starts, int end) {
        int lo = 0;
        int hi = starts.length;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (starts[mid] <= end) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }

    private int[] withIndex(int[] a, int x) { // a sorted copy of a with x added
        int[] b = Arrays.copyOf(a, a.length + 1);
        b[a.length] = x;
        Arrays.sort(b);
        return b;
    }
}
