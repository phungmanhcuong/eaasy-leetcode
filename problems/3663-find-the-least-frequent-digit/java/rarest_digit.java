class Solution {
    public int getLeastFrequentDigit(int n) {
        int[] count = new int[10];
        for (int x = n; x > 0; x /= 10) {
            count[x % 10]++;
        }
        if (n == 0) {
            count[0] = 1;
        }
        int best = -1;
        for (int d = 0; d <= 9; d++) {
            if (count[d] > 0 && (best == -1 || count[d] < count[best])) {
                best = d; // strictly fewer: ties keep the smaller digit
            }
        }
        return best;
    }
}
