class Solution {
    public int bagOfTokensScore(int[] tokens, int power) {
        int[] a = tokens.clone();
        Arrays.sort(a);
        int lo = 0;
        int hi = a.length - 1;
        int score = 0;
        int best = 0;
        while (lo <= hi) {
            if (power >= a[lo]) {
                power -= a[lo++]; // a point for the lowest possible price
                score++;
                best = Math.max(best, score);
            } else if (score > 0 && lo < hi) {
                power += a[hi--]; // a point buys the largest amount of power
                score--;
            } else {
                break;
            }
        }
        return best;
    }
}
