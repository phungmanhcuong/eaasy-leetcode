class Solution {
    public int countValidPrefixes(String s) {
        int diff = 0; // 1s minus 0s so far
        int count = 0;
        for (char c : s.toCharArray()) {
            diff += c == '1' ? 1 : -1;
            if (Math.abs(diff) <= 1) {
                count++; // counts differ by at most 1: they can alternate
            }
        }
        return count;
    }
}
