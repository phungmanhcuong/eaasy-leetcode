class Solution {
    public int equalSubstring(String s, String t, int maxCost) {
        int best = 0;
        int cost = 0; // cost of converting the window s[left..right] into t[left..right]
        int left = 0;
        for (int right = 0; right < s.length(); right++) {
            cost += Math.abs(s.charAt(right) - t.charAt(right));
            while (cost > maxCost) {
                cost -= Math.abs(s.charAt(left) - t.charAt(left));
                left++;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
