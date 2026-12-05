class Solution {
    public int takeCharacters(String s, int k) {
        int n = s.length();
        int[] outside = new int[3]; // letters NOT in the middle window (the ones we take)
        for (char c : s.toCharArray()) {
            outside[c - 'a']++;
        }
        if (outside[0] < k || outside[1] < k || outside[2] < k) {
            return -1; // not enough letters even if we take everything
        }
        int best = 0; // longest middle we can leave untouched
        int left = 0;
        for (int right = 0; right < n; right++) {
            outside[s.charAt(right) - 'a']--; // this letter moves into the middle
            while (outside[s.charAt(right) - 'a'] < k) {
                outside[s.charAt(left++) - 'a']++; // too few left outside: shrink the middle
            }
            best = Math.max(best, right - left + 1);
        }
        return n - best;
    }
}
