class Solution {
    public long countCompleteDayPairs(int[] hours) {
        long[] seen = new long[24]; // how many earlier numbers have each remainder
        long pairs = 0;
        for (int h : hours) {
            int r = h % 24;
            pairs += seen[(24 - r) % 24]; // remainders that add up to 24 (or 0)
            seen[r]++;
        }
        return pairs;
    }
}
