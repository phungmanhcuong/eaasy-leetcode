class Solution {
    public long minInitialStrength(int[] monsters, int[][] boosts) {
        int n = monsters.length;
        long[] bonus = new long[n + 1];
        for (int[] b : boosts) {
            bonus[b[0]] += b[2];
            bonus[b[1] + 1] -= b[2]; // difference array
        }
        for (int i = 1; i <= n; i++) {
            bonus[i] += bonus[i - 1];
        }
        long lo = 0;
        long hi = 0;
        for (int m : monsters) {
            hi += m; // enough to beat everything without any bonus
        }
        while (lo < hi) {
            long mid = (lo + hi) / 2;
            if (wins(monsters, bonus, mid)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    private boolean wins(int[] monsters, long[] bonus, long strength) {
        for (int i = 0; i < monsters.length; i++) {
            if (strength + bonus[i] < monsters[i]) {
                return false;
            }
            strength = Math.max(0, strength - monsters[i]); // the bonus is not spent
        }
        return true;
    }
}
