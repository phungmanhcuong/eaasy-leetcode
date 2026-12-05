class Solution {
    public String breakPalindrome(String palindrome) {
        int n = palindrome.length();
        if (n == 1) {
            return ""; // any single letter is a palindrome
        }
        char[] c = palindrome.toCharArray();
        for (int i = 0; i < n / 2; i++) { // the middle letter of an odd length cannot break it
            if (c[i] != 'a') {
                c[i] = 'a'; // the earliest letter we can make smaller
                return new String(c);
            }
        }
        c[n - 1] = 'b'; // all a's: the smallest damage is at the very end
        return new String(c);
    }
}
