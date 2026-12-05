class Solution {
    private double[] xs;
    private int[] cover;
    private double[] len;

    public double separateSquares(int[][] squares) {
        int n = squares.length;
        TreeSet<Double> set = new TreeSet<>();
        double[][] events = new double[2 * n][]; // {y, x1, x2, +1 enter / -1 leave}
        for (int i = 0; i < n; i++) {
            double x = squares[i][0];
            double y = squares[i][1];
            double l = squares[i][2];
            set.add(x);
            set.add(x + l);
            events[2 * i] = new double[] {y, x, x + l, 1};
            events[2 * i + 1] = new double[] {y + l, x, x + l, -1};
        }
        xs = new double[set.size()];
        int k = 0;
        for (double v : set) {
            xs[k++] = v;
        }
        Arrays.sort(events, (a, b) -> Double.compare(a[0], b[0]));
        double total = sweep(events, -1);
        return sweep(events, total / 2);
    }

    /** With half < 0: the union area. Otherwise: the y where the area below reaches half. */
    private double sweep(double[][] events, double half) {
        int m = xs.length;
        cover = new int[4 * m];
        len = new double[4 * m];
        double area = 0;
        double prevY = events[0][0];
        for (double[] e : events) {
            double width = len[1]; // covered width in the strip [prevY, e[0]]
            double strip = width * (e[0] - prevY);
            if (half >= 0 && width > 0 && area + strip >= half) {
                return prevY + (half - area) / width; // the line is inside this strip
            }
            area += strip;
            prevY = e[0];
            update(1, 0, m - 1, index(e[1]), index(e[2]), (int) e[3]);
        }
        return half >= 0 ? prevY : area;
    }

    private int index(double x) {
        return Arrays.binarySearch(xs, x);
    }

    /** Add d to the cover of the x gaps from position a to position b (gap i is xs[i] .. xs[i+1]). */
    private void update(int node, int l, int r, int a, int b, int d) {
        if (b <= l || r <= a) {
            return;
        }
        if (a <= l && r <= b) {
            cover[node] += d;
        } else {
            int mid = (l + r) / 2;
            update(2 * node, l, mid, a, b, d);
            update(2 * node + 1, mid, r, a, b, d);
        }
        if (cover[node] > 0) {
            len[node] = xs[r] - xs[l]; // fully covered
        } else if (r - l == 1) {
            len[node] = 0;
        } else {
            len[node] = len[2 * node] + len[2 * node + 1];
        }
    }
}
