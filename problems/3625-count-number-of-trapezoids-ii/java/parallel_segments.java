class Solution {
    public int countTrapezoids(int[][] points) {
        int n = points.length;
        Map<Long, Integer> bySlope = new HashMap<>(); // segments per direction
        Map<String, Integer> byLine = new HashMap<>(); // segments per line
        Map<Long, Integer> byMid = new HashMap<>(); // segments per midpoint
        Map<String, Integer> byMidSlope = new HashMap<>(); // segments per (midpoint, direction)
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int dx = points[j][0] - points[i][0];
                int dy = points[j][1] - points[i][1];
                int g = gcd(Math.abs(dx), Math.abs(dy));
                dx /= g;
                dy /= g;
                if (dx < 0 || (dx == 0 && dy < 0)) { // one sign for each direction
                    dx = -dx;
                    dy = -dy;
                }
                long slope = (long) dx * 10_000 + dy;
                long offset = (long) dy * points[i][0] - (long) dx * points[i][1]; // the same for every point of the line
                long mid = (long) (points[i][0] + points[j][0]) * 10_000 + (points[i][1] + points[j][1]);
                bySlope.merge(slope, 1, Integer::sum);
                byLine.merge(slope + ":" + offset, 1, Integer::sum);
                byMid.merge(mid, 1, Integer::sum);
                byMidSlope.merge(mid + ":" + slope, 1, Integer::sum);
            }
        }
        long parallel = pairs(bySlope.values()) - pairs(byLine.values()); // two parallel sides on different lines
        long parallelograms = pairs(byMid.values()) - pairs(byMidSlope.values()); // diagonals cross at their midpoint
        return (int) (parallel - parallelograms); // a parallelogram was counted twice above
    }

    private long pairs(Collection<Integer> counts) {
        long s = 0;
        for (long c : counts) {
            s += c * (c - 1) / 2;
        }
        return s;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
