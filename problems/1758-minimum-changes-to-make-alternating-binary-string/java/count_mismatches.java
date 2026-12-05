class Solution {
    public int minOperations(String s) {
        int diff = 0; // positions that differ from the pattern 0101...
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) - '0' != i % 2) {
                diff++;
            }
        }
        return Math.min(diff, s.length() - diff); // the pattern 1010... differs everywhere else
    }
}
