class Solution {
    public int[] closestPrimes(int left, int right) {
        boolean[] composite = new boolean[right + 1];
        composite[0] = true;
        if (right >= 1) {
            composite[1] = true;
        }
        for (int i = 2; (long) i * i <= right; i++) {
            if (!composite[i]) {
                for (int j = i * i; j <= right; j += i) {
                    composite[j] = true;
                }
            }
        }
        int[] best = {-1, -1};
        int prev = -1;
        for (int x = left; x <= right; x++) {
            if (!composite[x]) {
                if (prev != -1 && (best[0] == -1 || x - prev < best[1] - best[0])) {
                    best = new int[] {prev, x}; // strictly closer: ties keep the earlier pair
                }
                prev = x;
            }
        }
        return best;
    }
}
