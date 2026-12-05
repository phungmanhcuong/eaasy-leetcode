class Solution {
    public double minTime(int n, int k, int m, int[] time, double[] mul) {
        int full = (1 << n) - 1;
        int[] slowest = new int[1 << n]; // the largest time in each group
        for (int g = 1; g <= full; g++) {
            int low = Integer.numberOfTrailingZeros(g);
            slowest[g] = Math.max(slowest[g & (g - 1)], time[low]);
        }
        // state: (people still at the base, stage, boat at the base? 0/1)
        double[][][] best = new double[1 << n][m][2];
        for (double[][] a : best) {
            for (double[] b : a) {
                Arrays.fill(b, Double.MAX_VALUE);
            }
        }
        best[full][0][1] = 0;
        PriorityQueue<double[]> heap = new PriorityQueue<>((a, b) -> Double.compare(a[0], b[0]));
        heap.add(new double[] {0, full, 0, 1});
        while (!heap.isEmpty()) {
            double[] cur = heap.poll();
            double t = cur[0];
            int base = (int) cur[1];
            int stage = (int) cur[2];
            int boatHome = (int) cur[3];
            if (t > best[base][stage][boatHome]) {
                continue;
            }
            if (base == 0) {
                return t; // everyone has crossed
            }
            if (boatHome == 1) {
                for (int g = base; g > 0; g = (g - 1) & base) { // a group leaves the base
                    if (Integer.bitCount(g) > k) {
                        continue;
                    }
                    double d = slowest[g] * mul[stage];
                    int ns = (int) ((stage + (long) Math.floor(d)) % m);
                    relax(best, heap, t + d, base & ~g, ns, 0);
                }
            } else {
                int away = full & ~base;
                for (int p = 0; p < n; p++) { // one person brings the boat back
                    if ((away >> p & 1) == 1) {
                        double d = time[p] * mul[stage];
                        int ns = (int) ((stage + (long) Math.floor(d)) % m);
                        relax(best, heap, t + d, base | 1 << p, ns, 1);
                    }
                }
            }
        }
        return -1.0;
    }

    private void relax(double[][][] best, PriorityQueue<double[]> heap, double t, int base, int stage, int boat) {
        if (t < best[base][stage][boat]) {
            best[base][stage][boat] = t;
            heap.add(new double[] {t, base, stage, boat});
        }
    }
}
