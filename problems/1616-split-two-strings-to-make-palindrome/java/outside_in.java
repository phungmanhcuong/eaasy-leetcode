class Solution {
    public boolean checkPalindromeFormation(String a, String b) {
        return works(a, b) || works(b, a);
    }

    /** Can a's prefix + b's suffix be a palindrome? */
    private boolean works(String a, String b) {
        int i = 0;
        int j = b.length() - 1;
        while (i < j && a.charAt(i) == b.charAt(j)) {
            i++; // a's start mirrors b's end
            j--;
        }
        // the part in between comes wholly from a or wholly from b
        return isPalindrome(a, i, j) || isPalindrome(b, i, j);
    }

    private boolean isPalindrome(String s, int i, int j) {
        while (i < j) {
            if (s.charAt(i++) != s.charAt(j--)) {
                return false;
            }
        }
        return true;
    }
}
