class Solution {
    public int largestInteger(int n, int s) {
        if (s > 9 * n) {
            return -1; // even all nines are not enough
        }
        int value = 0;
        for (int i = 0; i < n; i++) {
            int d = Math.min(9, s); // the biggest digit that still fits, as early as possible
            value = value * 10 + d;
            s -= d;
        }
        return value;
    }
}
