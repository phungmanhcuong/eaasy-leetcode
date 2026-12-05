class Solution {
    public String greatestLetter(String s) {
        boolean[] seen = new boolean[128];
        for (char c : s.toCharArray()) {
            seen[c] = true;
        }
        for (char c = 'Z'; c >= 'A'; c--) {
            if (seen[c] && seen[Character.toLowerCase(c)]) {
                return String.valueOf(c); // the first hit from Z is the greatest
            }
        }
        return "";
    }
}
