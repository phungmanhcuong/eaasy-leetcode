class Solution {
    public int removePalindromeSub(String s) {
        for (int i = 0, j = s.length() - 1; i < j; i++, j--) {
            if (s.charAt(i) != s.charAt(j)) {
                return 2; // all the a's form a palindrome, then all the b's do
            }
        }
        return 1; // the whole string is a palindrome
    }
}
