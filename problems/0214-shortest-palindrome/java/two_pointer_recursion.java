class Solution {
    public String shortestPalindrome(String s) {
        int n = s.length();
        int i = 0;
        for (int j = n - 1; j >= 0; j--) {
            if (s.charAt(i) == s.charAt(j)) {
                i++; // i ends at least as far as the longest palindromic prefix reaches
            }
        }
        if (i == n) {
            return s; // the whole string is a palindrome
        }
        String tail = s.substring(i); // certainly not part of the palindromic prefix
        String mirror = new StringBuilder(tail).reverse().toString();
        return mirror + shortestPalindrome(s.substring(0, i)) + tail;
    }
}
