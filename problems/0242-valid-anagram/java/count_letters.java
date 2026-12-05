class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++; // one more of this letter in s
            count[t.charAt(i) - 'a']--; // one more in t
        }
        for (int c : count) {
            if (c != 0) {
                return false; // some letter occurs more often in one string than in the other
            }
        }
        return true;
    }
}
