class Solution {
    public int minOperations(String s) {
        int n = s.length();
        boolean sorted = true;
        char lo = 'z';
        char hi = 'a';
        for (int i = 0; i < n; i++) {
            if (i > 0 && s.charAt(i - 1) > s.charAt(i)) {
                sorted = false;
            }
            lo = (char) Math.min(lo, s.charAt(i));
            hi = (char) Math.max(hi, s.charAt(i));
        }
        if (sorted) {
            return 0;
        }
        if (n == 2) {
            return -1; // only single letters can be sorted, which changes nothing
        }
        if (s.charAt(0) == lo || s.charAt(n - 1) == hi) {
            return 1; // sort everything except that end
        }
        boolean minBeforeEnd = s.substring(0, n - 1).indexOf(lo) >= 0; // can reach the front without touching the end
        boolean maxAfterStart = s.substring(1).indexOf(hi) >= 0; // can reach the back without touching the front
        return minBeforeEnd || maxAfterStart ? 2 : 3;
    }
}
