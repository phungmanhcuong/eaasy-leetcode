class Solution {
    public int longestSubstring(String s, int k) {
        int best = 0;
        for (int target = 1; target <= 26; target++) { // windows with exactly `target` distinct letters
            int[] count = new int[26];
            int distinct = 0; // distinct letters in the window
            int enough = 0; // letters in the window with count >= k
            int left = 0;
            for (int right = 0; right < s.length(); right++) {
                int c = s.charAt(right) - 'a';
                if (count[c]++ == 0) {
                    distinct++;
                }
                if (count[c] == k) {
                    enough++;
                }
                while (distinct > target) { // too many kinds of letters: shrink
                    int d = s.charAt(left++) - 'a';
                    if (count[d] == k) {
                        enough--;
                    }
                    if (--count[d] == 0) {
                        distinct--;
                    }
                }
                if (distinct == target && enough == target) {
                    best = Math.max(best, right - left + 1);
                }
            }
        }
        return best;
    }
}
