class Solution extends GuessGame {
    public int guessNumber(int n) {
        int lo = 1;
        int hi = n;
        while (lo <= hi) {
            int third = (hi - lo) / 3;
            int m1 = lo + third;
            int m2 = hi - third;
            int g1 = guess(m1);
            if (g1 == 0) {
                return m1;
            }
            if (g1 < 0) {
                hi = m1 - 1; // the pick is below m1
                continue;
            }
            int g2 = guess(m2);
            if (g2 == 0) {
                return m2;
            }
            if (g2 > 0) {
                lo = m2 + 1; // the pick is above m2
            } else {
                lo = m1 + 1; // the pick is strictly between m1 and m2
                hi = m2 - 1;
            }
        }
        return -1; // not reached: the pick is always in 1..n
    }
}
