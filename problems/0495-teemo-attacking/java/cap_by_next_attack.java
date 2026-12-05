class Solution {
    public int findPoisonedDuration(int[] timeSeries, int duration) {
        int total = 0;
        for (int i = 0; i + 1 < timeSeries.length; i++) {
            // this attack's poison is cut short if the next attack comes before it runs out
            total += Math.min(duration, timeSeries[i + 1] - timeSeries[i]);
        }
        return total + duration; // nothing interrupts the last attack
    }
}
