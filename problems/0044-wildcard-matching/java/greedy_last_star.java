class Solution {
    public boolean isMatch(String s, String p) {
        int i = 0; // position in the text
        int j = 0; // position in the pattern
        int star = -1; // pattern index of the last star seen
        int mark = 0; // text position up to which that star has been stretched
        while (i < s.length()) {
            if (j < p.length() && (p.charAt(j) == '?' || p.charAt(j) == s.charAt(i))) {
                i++; // one character matches one character
                j++;
            } else if (j < p.length() && p.charAt(j) == '*') {
                star = j; // remember the star; first try it as empty
                mark = i;
                j++;
            } else if (star != -1) {
                mark++; // mismatch: let the last star take one more character and retry after it
                i = mark;
                j = star + 1;
            } else {
                return false; // mismatch and no star to fall back on
            }
        }
        while (j < p.length() && p.charAt(j) == '*') {
            j++; // the text is used up: only stars may remain
        }
        return j == p.length();
    }
}
