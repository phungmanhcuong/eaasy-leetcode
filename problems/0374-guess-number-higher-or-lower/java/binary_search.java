class Solution extends GuessGame {
    public int guessNumber(int n) {
        int lo = 1;
        int hi = n;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2; // lo + hi would overflow for n near 2^31
            if (guess(mid) <= 0) {
                hi = mid; // the pick is mid or lower
            } else {
                lo = mid + 1; // the pick is higher
            }
        }
        return lo;
    }
}
