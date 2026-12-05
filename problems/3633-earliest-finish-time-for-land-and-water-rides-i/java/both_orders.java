class Solution {
    public int earliestFinishTime(int[] landStartTime, int[] landDuration, int[] waterStartTime, int[] waterDuration) {
        int best = Integer.MAX_VALUE;
        for (int i = 0; i < landStartTime.length; i++) {
            for (int j = 0; j < waterStartTime.length; j++) {
                int landEnd = landStartTime[i] + landDuration[i];
                int landFirst = Math.max(landEnd, waterStartTime[j]) + waterDuration[j]; // land, then water
                int waterEnd = waterStartTime[j] + waterDuration[j];
                int waterFirst = Math.max(waterEnd, landStartTime[i]) + landDuration[i]; // water, then land
                best = Math.min(best, Math.min(landFirst, waterFirst));
            }
        }
        return best;
    }
}
