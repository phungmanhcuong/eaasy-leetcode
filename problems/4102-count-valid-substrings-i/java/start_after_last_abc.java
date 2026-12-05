class Solution {
    public long countValidSubstrings(String s) {
        long total = 0;
        int lastStart = -1; // start of the latest "abc" fully inside s[0 .. r]
        for (int r = 0; r < s.length(); r++) {
            if (r >= 2 && s.charAt(r - 2) == 'a' && s.charAt(r - 1) == 'b' && s.charAt(r) == 'c') {
                lastStart = r - 2;
            }
            total += r - lastStart; // starts from lastStart + 1 to r avoid every "abc"
        }
        return total;
    }
}
