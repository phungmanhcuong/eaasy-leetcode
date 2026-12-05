class Solution {
    public int findPoisonedDuration(int[] timeSeries, int duration) {
        int total = 0;
        int poisonedUntil = 0; // first second that is no longer poisoned
        for (int t : timeSeries) {
            int end = t + duration;
            total += end - Math.max(t, poisonedUntil); // only the seconds that are not already counted
            poisonedUntil = end;
        }
        return total;
    }
}
