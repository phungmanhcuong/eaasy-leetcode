class Solution {
    public int convertTime(String current, String correct) {
        int diff = minutes(correct) - minutes(current);
        int ops = 0;
        for (int step : new int[] {60, 15, 5, 1}) { // each step divides the one before
            ops += diff / step;
            diff %= step;
        }
        return ops;
    }

    private int minutes(String t) {
        return Integer.parseInt(t.substring(0, 2)) * 60 + Integer.parseInt(t.substring(3));
    }
}
