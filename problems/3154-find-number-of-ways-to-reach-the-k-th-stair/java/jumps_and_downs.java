class Solution {
    public int waysToReachStair(int k) {
        int total = 0;
        for (int j = 0; j <= 31; j++) { // j up-jumps
            long climbed = (1L << j) - 1; // 1 + 2 + 4 + ... + 2^(j-1)
            long downs = 1 + climbed - k; // down-steps needed to end on k (we start on stair 1)
            if (downs >= 0 && downs <= j + 1) {
                total += comb(j + 1, (int) downs); // no two downs in a row: one per gap at most
            }
        }
        return total;
    }

    private int comb(int n, int r) {
        long c = 1;
        for (int i = 0; i < r; i++) {
            c = c * (n - i) / (i + 1);
        }
        return (int) c;
    }
}
