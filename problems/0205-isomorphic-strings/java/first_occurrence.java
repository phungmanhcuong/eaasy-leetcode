class Solution {
    public boolean isIsomorphic(String s, String t) {
        int[] lastS = new int[128]; // position (plus 1) where each character of s was last seen
        int[] lastT = new int[128];
        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i);
            char b = t.charAt(i);
            if (lastS[a] != lastT[b]) {
                return false; // the two characters did not appear together the last time
            }
            lastS[a] = i + 1;
            lastT[b] = i + 1;
        }
        return true;
    }
}
