class Solution {
    public String reverseWords(String s) {
        StringBuilder res = new StringBuilder();
        int i = s.length() - 1;
        while (i >= 0) {
            while (i >= 0 && s.charAt(i) == ' ') {
                i--; // skip spaces
            }
            if (i < 0) {
                break;
            }
            int end = i;
            while (i >= 0 && s.charAt(i) != ' ') {
                i--; // s[i+1..end] is one word
            }
            if (res.length() > 0) {
                res.append(' ');
            }
            res.append(s, i + 1, end + 1);
        }
        return res.toString();
    }
}
