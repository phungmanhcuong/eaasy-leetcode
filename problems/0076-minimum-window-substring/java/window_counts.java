class Solution {
    public String minWindow(String s, String t) {
        int[] need = new int[128]; // need[c] > 0: the window still lacks that many copies of c
        for (int k = 0; k < t.length(); k++) {
            char c = t.charAt(k); // read t without copying it
            need[c]++;
        }
        int missing = t.length(); // total number of letters still lacking
        int bestStart = 0;
        int bestLen = Integer.MAX_VALUE;
        int left = 0;
        for (int right = 0; right < s.length(); right++) {
            if (need[s.charAt(right)]-- > 0) {
                missing--; // this letter was really needed
            }
            while (missing == 0) { // the window covers t: record it and try to shrink
                if (right - left + 1 < bestLen) {
                    bestLen = right - left + 1;
                    bestStart = left;
                }
                if (++need[s.charAt(left++)] > 0) {
                    missing++; // the letter that left was needed: the window no longer covers t
                }
            }
        }
        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLen);
    }
}
