class Solution {
    public int characterReplacement(String s, int k) {
        int best = 0;
        for (char target = 'A'; target <= 'Z'; target++) { // make the window all `target`
            int others = 0; // letters in the window that would have to be changed
            int left = 0;
            for (int right = 0; right < s.length(); right++) {
                if (s.charAt(right) != target) {
                    others++;
                }
                while (others > k) {
                    if (s.charAt(left++) != target) {
                        others--;
                    }
                }
                best = Math.max(best, right - left + 1);
            }
        }
        return best;
    }
}
