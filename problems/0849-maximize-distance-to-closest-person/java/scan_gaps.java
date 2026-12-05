class Solution {
    public int maxDistToClosest(int[] seats) {
        int n = seats.length;
        int best = 0;
        int last = -1; // index of the last occupied seat seen
        for (int i = 0; i < n; i++) {
            if (seats[i] == 1) {
                if (last < 0) {
                    best = i; // empty seats before the first person: sit at the very start
                } else {
                    best = Math.max(best, (i - last) / 2); // sit in the middle of the gap
                }
                last = i;
            }
        }
        return Math.max(best, n - 1 - last); // empty seats after the last person: sit at the very end
    }
}
