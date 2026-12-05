class Solution {
    public int distinctPoints(String s, int k) {
        int n = s.length();
        int[] px = new int[n + 1]; // prefix sums of the moves
        int[] py = new int[n + 1];
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            px[i + 1] = px[i] + (c == 'R' ? 1 : c == 'L' ? -1 : 0);
            py[i + 1] = py[i] + (c == 'U' ? 1 : c == 'D' ? -1 : 0);
        }
        Set<Long> ends = new HashSet<>();
        for (int i = 0; i + k <= n; i++) {
            long x = px[n] - (px[i + k] - px[i]); // the full walk minus the removed window
            long y = py[n] - (py[i + k] - py[i]);
            ends.add(x * 1_000_003L + y);
        }
        return ends.size();
    }
}
