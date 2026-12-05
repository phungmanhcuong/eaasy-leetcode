class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] last = new int[128]; // last[c] = index after the latest c; 0 means not seen
        int best = 0;
        int left = 0; // the window is s[left..right]
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            left = Math.max(left, last[c]); // jump past the previous c, never backwards
            best = Math.max(best, right - left + 1);
            last[c] = right + 1;
        }
        return best;
    }
}
