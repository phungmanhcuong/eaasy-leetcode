class Solution {
    public boolean hasSpecialSubstring(String s, int k) {
        int i = 0;
        while (i < s.length()) {
            int j = i;
            while (j < s.length() && s.charAt(j) == s.charAt(i)) {
                j++;
            }
            if (j - i == k) { // a whole run of exactly k letters
                return true;
            }
            i = j;
        }
        return false;
    }
}
