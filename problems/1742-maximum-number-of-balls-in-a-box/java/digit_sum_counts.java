class Solution {
    public int countBalls(int lowLimit, int highLimit) {
        int[] box = new int[46]; // digit sums of numbers up to 10^5 are at most 45
        int best = 0;
        for (int x = lowLimit; x <= highLimit; x++) {
            int s = 0;
            for (int v = x; v > 0; v /= 10) {
                s += v % 10;
            }
            best = Math.max(best, ++box[s]);
        }
        return best;
    }
}
