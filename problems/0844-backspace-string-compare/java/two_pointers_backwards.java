class Solution {
    public boolean backspaceCompare(String s, String t) {
        int i = s.length() - 1;
        int j = t.length() - 1;
        while (true) {
            i = nextKept(s, i);
            j = nextKept(t, j);
            if (i < 0 || j < 0) {
                return i < 0 && j < 0; // both must run out together
            }
            if (s.charAt(i) != t.charAt(j)) {
                return false;
            }
            i--;
            j--;
        }
    }

    /** The largest index <= i whose character survives, or -1. */
    private int nextKept(String str, int i) {
        int skip = 0; // backspaces still waiting to delete a character
        while (i >= 0) {
            if (str.charAt(i) == '#') {
                skip++;
            } else if (skip > 0) {
                skip--; // this character is deleted
            } else {
                break;
            }
            i--;
        }
        return i;
    }
}
