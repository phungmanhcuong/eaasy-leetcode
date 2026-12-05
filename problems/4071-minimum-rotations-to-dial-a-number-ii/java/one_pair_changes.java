class Solution {
    public int minRotations(int n, String s) {
        int[] d = new int[n];
        for (int i = 0; i < n; i++) {
            d[i] = s.charAt(i) - '0';
        }
        int base = dist(0, d[0]);
        for (int i = 0; i + 1 < n; i++) {
            base += dist(d[i], d[i + 1]); // dialing without any reversal
        }
        int best = base;
        for (int k = 0; k < n; k++) { // reverse s[k .. n - 1]: only the move into it changes
            int before = k == 0 ? 0 : d[k - 1];
            best = Math.min(best, base - dist(before, d[k]) + dist(before, d[n - 1]));
        }
        return best;
    }

    private int dist(int a, int b) {
        int x = Math.abs(a - b);
        return Math.min(x, 10 - x);
    }
}
