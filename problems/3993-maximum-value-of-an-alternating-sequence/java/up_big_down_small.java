class Solution {
    public long maximumValue(int n, int s, int m) {
        long best = s;
        long steps = n - 1L;
        long upFirst = steps % 2 == 1 ? steps : steps - 1; // last step is up: an odd number of steps
        if (upFirst >= 1) {
            long ups = (upFirst + 1) / 2;
            long downs = upFirst / 2;
            best = Math.max(best, s + ups * m - downs); // up by m, down by 1, ...
        }
        long downFirst = steps % 2 == 0 ? steps : steps - 1; // last step is up: an even number of steps
        if (downFirst >= 2) {
            best = Math.max(best, s + (downFirst / 2) * (m - 1L)); // down by 1, up by m, ...
        }
        return best;
    }
}
