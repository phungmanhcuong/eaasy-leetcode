class Solution {
    public int characterReplacement(String s, int k) {
        int[] count = new int[26];
        int maxCount = 0; // highest count of one letter seen in any window so far
        int left = 0;
        for (int right = 0; right < s.length(); right++) {
            maxCount = Math.max(maxCount, ++count[s.charAt(right) - 'A']);
            // the window needs (length - count of its most frequent letter) changes
            if (right - left + 1 - maxCount > k) {
                count[s.charAt(left++) - 'A']--; // too many: slide, keeping the window's size
            }
        }
        return s.length() - left; // the window never shrinks: its final size is the best size found
    }
}
