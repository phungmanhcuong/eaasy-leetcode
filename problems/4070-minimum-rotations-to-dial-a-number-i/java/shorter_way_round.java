class Solution {
    public int minRotations(String s) {
        int at = 0;
        int total = 0;
        for (char c : s.toCharArray()) {
            int d = Math.abs(c - '0' - at);
            total += Math.min(d, 10 - d); // the shorter way around
            at = c - '0';
        }
        return total;
    }
}
