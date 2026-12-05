class Solution {
    public int minSteps(int n) {
        int[] steps = new int[n + 1]; // steps[i]: fewest operations to have exactly i characters
        for (int i = 2; i <= n; i++) {
            steps[i] = i; // copy the single 'A' once, then paste i - 1 times
            for (int d = 2; d * d <= i; d++) {
                if (i % d == 0) {
                    // reach d characters, copy, paste (i / d - 1) times; or the same with i / d
                    steps[i] = Math.min(steps[i], steps[d] + i / d);
                    steps[i] = Math.min(steps[i], steps[i / d] + d);
                }
            }
        }
        return steps[n];
    }
}
