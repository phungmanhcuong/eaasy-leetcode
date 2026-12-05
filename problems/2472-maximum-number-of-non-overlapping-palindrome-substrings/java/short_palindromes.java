class Solution {
    public int maxPalindromes(String s, int k) {
        int n = s.length();
        int count = 0;
        int i = 0;
        while (i + k <= n) {
            if (isPalindrome(s, i, i + k - 1)) {
                count++;
                i += k; // take it: it ends as early as possible
            } else if (i + k + 1 <= n && isPalindrome(s, i, i + k)) {
                count++;
                i += k + 1;
            } else {
                i++;
            }
        }
        return count;
    }

    private boolean isPalindrome(String s, int lo, int hi) {
        while (lo < hi) {
            if (s.charAt(lo++) != s.charAt(hi--)) {
                return false;
            }
        }
        return true;
    }
}
