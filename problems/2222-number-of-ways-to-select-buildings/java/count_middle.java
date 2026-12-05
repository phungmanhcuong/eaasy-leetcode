class Solution {
    public long numberOfWays(String s) {
        long total0 = 0;
        for (char c : s.toCharArray()) {
            if (c == '0') {
                total0++;
            }
        }
        long total1 = s.length() - total0;
        long seen0 = 0;
        long seen1 = 0;
        long ways = 0;
        for (char c : s.toCharArray()) {
            if (c == '0') { // the middle of 1-0-1
                ways += seen1 * (total1 - seen1);
                seen0++;
            } else { // the middle of 0-1-0
                ways += seen0 * (total0 - seen0);
                seen1++;
            }
        }
        return ways;
    }
}
