class Solution {
    public int maxDistance(int side, int[][] points, int k) {
        int n = points.length;
        long[] pos = new long[n];
        for (int i = 0; i < n; i++) {
            pos[i] = position(side, points[i][0], points[i][1]);
        }
        Arrays.sort(pos);
        long perimeter = 4L * side;
        int lo = 0;
        int hi = side; // k >= 4, so the answer is at most the side length
        while (lo < hi) {
            int mid = (lo + hi + 1) / 2;
            if (fits(pos, perimeter, k, mid)) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return lo;
    }

    /** Where (x, y) is when walking the border: up the left side, right along the top, down the right, left along the bottom. */
    private long position(int side, int x, int y) {
        if (x == 0) {
            return y;
        }
        if (y == side) {
            return (long) side + x;
        }
        if (x == side) {
            return 3L * side - y;
        }
        return 4L * side - x;
    }

    private boolean fits(long[] pos, long perimeter, int k, int d) {
        int n = pos.length;
        for (int start = 0; start < n; start++) {
            long limit = pos[start] + perimeter - d; // the last point must be d before coming back around
            int cur = start;
            int taken = 1;
            while (taken < k) {
                int next = firstAtLeast(pos, pos[cur] + d);
                if (next == n || pos[next] > limit) {
                    break;
                }
                cur = next;
                taken++;
            }
            if (taken == k) {
                return true;
            }
        }
        return false;
    }

    private int firstAtLeast(long[] a, long x) {
        int lo = 0;
        int hi = a.length;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (a[mid] < x) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }
}
