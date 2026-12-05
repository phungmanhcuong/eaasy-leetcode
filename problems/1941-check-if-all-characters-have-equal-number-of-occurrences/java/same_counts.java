class Solution {
    public boolean areOccurrencesEqual(String s) {
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        int target = 0;
        for (int c : count) {
            if (c == 0) {
                continue; // letters that do not appear do not count
            }
            if (target == 0) {
                target = c;
            } else if (c != target) {
                return false;
            }
        }
        return true;
    }
}
