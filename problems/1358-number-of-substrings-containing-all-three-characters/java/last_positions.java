class Solution {
    public int numberOfSubstrings(String s) {
        int[] last = {-1, -1, -1}; // last index of a, b, c seen so far
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
            // a substring ending at i contains all three iff it starts at or before the oldest of them
            count += Math.min(last[0], Math.min(last[1], last[2])) + 1;
        }
        return count;
    }
}
