class Solution {
    public long maxProduct(String s) {
        int n = s.length();
        int[] rad = new int[n]; // rad[c]: the odd palindrome around c has length 2 * rad[c] - 1
        for (int i = 0, l = 0, r = -1; i < n; i++) { // Manacher's algorithm (odd lengths)
            int k = i > r ? 1 : Math.min(rad[l + r - i], r - i + 1);
            while (i - k >= 0 && i + k < n && s.charAt(i - k) == s.charAt(i + k)) {
                k++;
            }
            rad[i] = k;
            if (i + k - 1 > r) {
                l = i - k + 1;
                r = i + k - 1;
            }
        }
        int[] endBest = new int[n]; // longest odd palindrome ending exactly at i (then at or before i)
        int[] startBest = new int[n]; // longest odd palindrome starting exactly at i (then at or after i)
        for (int c = 0; c < n; c++) {
            endBest[c + rad[c] - 1] = Math.max(endBest[c + rad[c] - 1], 2 * rad[c] - 1);
            startBest[c - rad[c] + 1] = Math.max(startBest[c - rad[c] + 1], 2 * rad[c] - 1);
        }
        for (int i = n - 2; i >= 0; i--) {
            endBest[i] = Math.max(endBest[i], endBest[i + 1] - 2); // trim one letter from each end
        }
        for (int i = 1; i < n; i++) {
            startBest[i] = Math.max(startBest[i], startBest[i - 1] - 2);
        }
        for (int i = 1; i < n; i++) {
            endBest[i] = Math.max(endBest[i], endBest[i - 1]); // ending at or before i
        }
        for (int i = n - 2; i >= 0; i--) {
            startBest[i] = Math.max(startBest[i], startBest[i + 1]); // starting at or after i
        }
        long best = 0;
        for (int i = 0; i + 1 < n; i++) {
            best = Math.max(best, (long) endBest[i] * startBest[i + 1]); // split between i and i + 1
        }
        return best;
    }
}
