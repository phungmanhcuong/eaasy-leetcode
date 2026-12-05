class Solution {
    public int numPairsDivisibleBy60(int[] time) {
        long[] count = new long[60];
        for (int t : time) {
            count[t % 60]++;
        }
        long pairs = count[0] * (count[0] - 1) / 2 + count[30] * (count[30] - 1) / 2; // within one bucket
        for (int r = 1; r < 30; r++) {
            pairs += count[r] * count[60 - r]; // across two different buckets
        }
        return (int) pairs;
    }
}
