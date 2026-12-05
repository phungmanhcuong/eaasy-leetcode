class Solution {
    public String lexSmallest(String s) {
        int n = s.length();
        String best = null;
        for (int k = 1; k <= n; k++) {
            String front = new StringBuilder(s.substring(0, k)).reverse() + s.substring(k); // first k reversed
            String back = s.substring(0, n - k) + new StringBuilder(s.substring(n - k)).reverse(); // last k reversed
            for (String t : new String[] {front, back}) {
                if (best == null || t.compareTo(best) < 0) {
                    best = t;
                }
            }
        }
        return best;
    }
}
