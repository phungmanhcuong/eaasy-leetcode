class DetectSquares {
    private final Map<Long, Integer> count = new HashMap<>(); // point -> how many times it was added
    private final List<int[]> points = new ArrayList<>(); // each distinct point once

    public DetectSquares() {
    }

    public void add(int[] point) {
        long key = key(point[0], point[1]);
        if (!count.containsKey(key)) {
            points.add(point);
        }
        count.merge(key, 1, Integer::sum);
    }

    public int count(int[] point) {
        int x = point[0];
        int y = point[1];
        int total = 0;
        for (int[] p : points) { // p is the corner opposite the query
            int dx = p[0] - x;
            int dy = p[1] - y;
            if (dx == 0 || Math.abs(dx) != Math.abs(dy)) {
                continue; // not a diagonal of a square with positive area
            }
            total += count.get(key(p[0], p[1]))
                * count.getOrDefault(key(p[0], y), 0) * count.getOrDefault(key(x, p[1]), 0);
        }
        return total;
    }

    private long key(int x, int y) {
        return (long) x * 2001 + y;
    }
}
