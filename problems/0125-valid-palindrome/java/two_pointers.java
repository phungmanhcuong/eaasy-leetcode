class Solution {
    public boolean isPalindrome(String s) {
        int lo = 0;
        int hi = s.length() - 1;
        while (lo < hi) {
            if (!Character.isLetterOrDigit(s.charAt(lo))) {
                lo++; // not part of the text that counts
            } else if (!Character.isLetterOrDigit(s.charAt(hi))) {
                hi--;
            } else {
                if (Character.toLowerCase(s.charAt(lo)) != Character.toLowerCase(s.charAt(hi))) {
                    return false;
                }
                lo++;
                hi--;
            }
        }
        return true;
    }
}
