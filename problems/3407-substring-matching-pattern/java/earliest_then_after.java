class Solution {
    public boolean hasMatch(String s, String p) {
        int star = p.indexOf('*');
        String left = p.substring(0, star);
        String right = p.substring(star + 1);
        int i = s.indexOf(left); // the earliest place leaves the most room after it
        return i != -1 && s.indexOf(right, i + left.length()) != -1;
    }
}
