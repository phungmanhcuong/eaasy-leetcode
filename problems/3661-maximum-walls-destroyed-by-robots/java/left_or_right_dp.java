class Solution {
    public int maxWalls(int[] robots, int[] distance, int[] walls) {
        int n = robots.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> Integer.compare(robots[a], robots[b]));
        int[] w = walls.clone();
        Arrays.sort(w);
        long[][] left = new long[n][2]; // range a robot covers shooting left / right
        long[][] right = new long[n][2];
        for (int t = 0; t < n; t++) {
            long p = robots[order[t]];
            long d = distance[order[t]];
            long prev = t > 0 ? robots[order[t - 1]] + 1L : Long.MIN_VALUE / 4; // bullets stop before a robot
            long next = t + 1 < n ? robots[order[t + 1]] - 1L : Long.MAX_VALUE / 4;
            left[t] = new long[] {Math.max(p - d, prev), p};
            right[t] = new long[] {p, Math.min(p + d, next)};
        }
        long goLeft = count(w, left[0][0], left[0][1]); // best total if this robot shoots left
        long goRight = count(w, right[0][0], right[0][1]);
        for (int t = 1; t < n; t++) {
            long here = count(w, left[t][0], left[t][1]);
            long overlap = count(w, Math.max(right[t - 1][0], left[t][0]), Math.min(right[t - 1][1], left[t][1]));
            long newLeft = Math.max(goLeft + here, goRight + here - overlap); // do not count shared walls twice
            long newRight = Math.max(goLeft, goRight) + count(w, right[t][0], right[t][1]);
            goLeft = newLeft;
            goRight = newRight;
        }
        return (int) Math.max(goLeft, goRight);
    }

    /** Walls with lo <= position <= hi. */
    private long count(int[] w, long lo, long hi) {
        if (lo > hi) {
            return 0;
        }
        return firstAbove(w, hi) - firstAbove(w, lo - 1);
    }

    private int firstAbove(int[] w, long x) {
        int a = 0;
        int b = w.length;
        while (a < b) {
            int mid = (a + b) / 2;
            if (w[mid] <= x) {
                a = mid + 1;
            } else {
                b = mid;
            }
        }
        return a;
    }
}
