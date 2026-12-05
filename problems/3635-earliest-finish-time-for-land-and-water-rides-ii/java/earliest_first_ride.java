class Solution {
    public int earliestFinishTime(int[] landStartTime, int[] landDuration, int[] waterStartTime, int[] waterDuration) {
        return Math.min(oneOrder(landStartTime, landDuration, waterStartTime, waterDuration),
                oneOrder(waterStartTime, waterDuration, landStartTime, landDuration));
    }

    /** Ride from group A first, then group B. */
    private int oneOrder(int[] aStart, int[] aDur, int[] bStart, int[] bDur) {
        int firstEnd = Integer.MAX_VALUE;
        for (int i = 0; i < aStart.length; i++) {
            firstEnd = Math.min(firstEnd, aStart[i] + aDur[i]); // ending earlier is never worse
        }
        int best = Integer.MAX_VALUE;
        for (int j = 0; j < bStart.length; j++) {
            best = Math.min(best, Math.max(firstEnd, bStart[j]) + bDur[j]);
        }
        return best;
    }
}
