class Solution {
    public int minPenalty(int period, int[] lights, int[] arrivalTime) {
        int green = 0;
        for (int g : lights) {
            green = Math.max(green, g); // the longest green phase is best for every car
        }
        int worst = 0;
        for (int t : arrivalTime) {
            int r = t % period;
            if (r >= green) {
                worst = Math.max(worst, period - r); // wait for the next green
            }
        }
        return worst;
    }
}
