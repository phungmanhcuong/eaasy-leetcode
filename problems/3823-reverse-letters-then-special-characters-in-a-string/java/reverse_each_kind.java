class Solution {
    public String reverseByType(String s) {
        StringBuilder letters = new StringBuilder();
        StringBuilder others = new StringBuilder();
        for (char c : s.toCharArray()) {
            (Character.isLetter(c) ? letters : others).append(c);
        }
        int li = letters.length();
        int oi = others.length();
        StringBuilder res = new StringBuilder();
        for (char c : s.toCharArray()) {
            res.append(Character.isLetter(c) ? letters.charAt(--li) : others.charAt(--oi)); // take from the end
        }
        return res.toString();
    }
}
