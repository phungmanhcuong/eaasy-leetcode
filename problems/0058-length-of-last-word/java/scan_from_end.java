class Solution {
    public int lengthOfLastWord(String s) {
        int i = s.length() - 1;
        while (i >= 0 && s.charAt(i) == ' ') {
            i--; // trailing spaces
        }
        int end = i;
        while (i >= 0 && s.charAt(i) != ' ') {
            i--; // the letters of the last word
        }
        return end - i;
    }
}
