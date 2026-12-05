class Solution {
    public String findLatestTime(String s) {
        for (int h = 11; h >= 0; h--) {
            for (int m = 59; m >= 0; m--) {
                String t = String.format("%02d:%02d", h, m);
                boolean ok = true;
                for (int i = 0; i < 5 && ok; i++) {
                    ok = s.charAt(i) == '?' || s.charAt(i) == t.charAt(i);
                }
                if (ok) {
                    return t; // the latest time that fits
                }
            }
        }
        return "";
    }
}
