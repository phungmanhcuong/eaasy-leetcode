class Solution {
    public int countBinarySubstrings(String s) {
        int count = 0;
        int prev = 0; // length of the previous run
        int cur = 1; // length of the current run
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                cur++;
            } else {
                count += Math.min(prev, cur); // substrings centred on the boundary between the two runs
                prev = cur;
                cur = 1;
            }
        }
        return count + Math.min(prev, cur); // the last pair of runs
    }
}
