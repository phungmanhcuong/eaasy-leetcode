class Solution {
    public int maxDistToClosest(int[] seats) {
        int n = seats.length;
        int[] left = new int[n]; // distance to the nearest person at or before i
        int last = -n; // "nobody yet": far away
        for (int i = 0; i < n; i++) {
            if (seats[i] == 1) {
                last = i;
            }
            left[i] = i - last;
        }
        int best = 0;
        last = 2 * n;
        for (int i = n - 1; i >= 0; i--) {
            if (seats[i] == 1) {
                last = i;
            }
            best = Math.max(best, Math.min(left[i], last - i)); // 0 at occupied seats
        }
        return best;
    }
}
