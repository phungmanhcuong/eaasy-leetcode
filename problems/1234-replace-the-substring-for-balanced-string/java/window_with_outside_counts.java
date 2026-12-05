class Solution {
    public int balancedString(String s) {
        int n = s.length();
        int quota = n / 4;
        int[] outside = new int[128]; // occurrences of each letter outside the current window
        for (char c : s.toCharArray()) {
            outside[c]++;
        }
        if (fits(outside, quota)) {
            return 0;
        }
        int best = n;
        int left = 0;
        for (int right = 0; right < n; right++) {
            outside[s.charAt(right)]--; // the window swallows s[right]
            while (left <= right && fits(outside, quota)) {
                best = Math.min(best, right - left + 1);
                outside[s.charAt(left)]++; // try a shorter window
                left++;
            }
        }
        return best;
    }

    private boolean fits(int[] outside, int quota) {
        return outside['Q'] <= quota && outside['W'] <= quota && outside['E'] <= quota && outside['R'] <= quota;
    }
}
