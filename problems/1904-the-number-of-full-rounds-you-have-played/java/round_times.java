class Solution {
    public int numberOfRounds(String loginTime, String logoutTime) {
        int in = minutes(loginTime);
        int out = minutes(logoutTime);
        if (out < in) {
            out += 24 * 60; // played past midnight
        }
        int firstStart = (in + 14) / 15; // the first round that starts after logging in (round up)
        int lastEnd = out / 15; // the last round boundary before logging out (round down)
        return Math.max(0, lastEnd - firstStart);
    }

    private int minutes(String t) {
        return Integer.parseInt(t.substring(0, 2)) * 60 + Integer.parseInt(t.substring(3));
    }
}
