class Solution {
    public int appendCharacters(String s, String t) {
        int j = 0; // how much of t is already found in s, in order
        for (int i = 0; i < s.length() && j < t.length(); i++) {
            if (s.charAt(i) == t.charAt(j)) {
                j++;
            }
        }
        return t.length() - j; // the rest must be added at the end
    }
}
