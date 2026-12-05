class Solution {
    public int secondsBetweenTimes(String startTime, String endTime) {
        return seconds(endTime) - seconds(startTime);
    }

    private int seconds(String t) { // "HH:MM:SS" -> seconds since midnight
        String[] p = t.split(":");
        return Integer.parseInt(p[0]) * 3600 + Integer.parseInt(p[1]) * 60 + Integer.parseInt(p[2]);
    }
}
