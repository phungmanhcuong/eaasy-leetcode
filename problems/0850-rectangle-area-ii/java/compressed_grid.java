class Solution {
    public int rectangleArea(int[][] rectangles) {
        final long mod = 1_000_000_007;
        TreeSet<Integer> xSet = new TreeSet<>();
        TreeSet<Integer> ySet = new TreeSet<>();
        for (int[] r : rectangles) {
            xSet.add(r[0]);
            xSet.add(r[2]);
            ySet.add(r[1]);
            ySet.add(r[3]);
        }
        Integer[] xs = xSet.toArray(new Integer[0]);
        Integer[] ys = ySet.toArray(new Integer[0]);
        Map<Integer, Integer> xi = new HashMap<>();
        Map<Integer, Integer> yi = new HashMap<>();
        for (int i = 0; i < xs.length; i++) {
            xi.put(xs[i], i);
        }
        for (int i = 0; i < ys.length; i++) {
            yi.put(ys[i], i);
        }
        boolean[][] covered = new boolean[xs.length][ys.length]; // cell (i, j): [xs[i], xs[i+1]) x [ys[j], ys[j+1])
        for (int[] r : rectangles) {
            for (int i = xi.get(r[0]); i < xi.get(r[2]); i++) {
                for (int j = yi.get(r[1]); j < yi.get(r[3]); j++) {
                    covered[i][j] = true;
                }
            }
        }
        long area = 0;
        for (int i = 0; i + 1 < xs.length; i++) {
            for (int j = 0; j + 1 < ys.length; j++) {
                if (covered[i][j]) {
                    area = (area + (long) (xs[i + 1] - xs[i]) * (ys[j + 1] - ys[j])) % mod;
                }
            }
        }
        return (int) area;
    }
}
