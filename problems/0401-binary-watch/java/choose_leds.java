class Solution {
    private static final int[] HOUR_VALUE = {8, 4, 2, 1, 0, 0, 0, 0, 0, 0};
    private static final int[] MINUTE_VALUE = {0, 0, 0, 0, 32, 16, 8, 4, 2, 1};
    private final List<String> res = new ArrayList<>();

    public List<String> readBinaryWatch(int turnedOn) {
        choose(0, turnedOn, 0, 0);
        return res;
    }

    /** Decide the LEDs from index `led` on; `left` LEDs must still be switched on. */
    private void choose(int led, int left, int hour, int minute) {
        if (hour > 11 || minute > 59) {
            return; // not a time
        }
        if (left == 0) {
            res.add(hour + ":" + (minute < 10 ? "0" : "") + minute);
            return;
        }
        for (int i = led; i < 10; i++) { // the next LED that is on
            choose(i + 1, left - 1, hour + HOUR_VALUE[i], minute + MINUTE_VALUE[i]);
        }
    }
}
