class Solution {
    public int maxScoreSightseeingPair(int[] values) {
        int best = Integer.MIN_VALUE;
        int bestLeft = values[0]; // largest values[i] + i over the indices passed so far
        for (int j = 1; j < values.length; j++) {
            best = Math.max(best, bestLeft + values[j] - j);
            bestLeft = Math.max(bestLeft, values[j] + j);
        }
        return best;
    }
}
