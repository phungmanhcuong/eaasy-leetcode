class Solution {
    public boolean isIsomorphic(String s, String t) {
        int[] toT = new int[128]; // toT[c]: the character of t that c maps to, plus 1 (0 means not set)
        int[] toS = new int[128];
        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i);
            char b = t.charAt(i);
            if (toT[a] == 0 && toS[b] == 0) {
                toT[a] = b + 1; // new pair: record it in both directions
                toS[b] = a + 1;
            } else if (toT[a] != b + 1 || toS[b] != a + 1) {
                return false; // a was mapped elsewhere, or b is already taken by another character
            }
        }
        return true;
    }
}
