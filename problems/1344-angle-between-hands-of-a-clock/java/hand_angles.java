class Solution {
    public double angleClock(int hour, int minutes) {
        double minuteHand = minutes * 6.0; // 360 degrees / 60 minutes
        double hourHand = (hour % 12) * 30.0 + minutes * 0.5; // 30 per hour, and it creeps 0.5 per minute
        double diff = Math.abs(hourHand - minuteHand);
        return Math.min(diff, 360 - diff); // the smaller way round
    }
}
