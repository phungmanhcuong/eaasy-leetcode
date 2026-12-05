class Solution {
    public String reverseOnlyLetters(String s) {
        char[] chars = s.toCharArray();
        int lo = 0;
        int hi = chars.length - 1;
        while (lo < hi) {
            if (!Character.isLetter(chars[lo])) {
                lo++; // a symbol stays where it is
            } else if (!Character.isLetter(chars[hi])) {
                hi--;
            } else {
                char t = chars[lo];
                chars[lo++] = chars[hi];
                chars[hi--] = t;
            }
        }
        return new String(chars);
    }
}
