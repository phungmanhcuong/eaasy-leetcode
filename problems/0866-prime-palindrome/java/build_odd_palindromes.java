class Solution {
    public int primePalindrome(int n) {
        if (n <= 11) {
            for (int x : new int[] {2, 3, 5, 7, 11}) { // 11 is the only prime palindrome of even length
                if (x >= n) {
                    return x;
                }
            }
        }
        // odd-length palindromes in increasing order: the left half (with the middle digit) counts up
        for (int half = 10; ; half++) {
            String left = Integer.toString(half);
            StringBuilder sb = new StringBuilder(left);
            for (int i = left.length() - 2; i >= 0; i--) {
                sb.append(left.charAt(i)); // mirror everything except the middle digit
            }
            long pal = Long.parseLong(sb.toString());
            if (pal >= n && isPrime(pal)) {
                return (int) pal;
            }
        }
    }

    private boolean isPrime(long x) {
        if (x < 2) {
            return false;
        }
        for (long d = 2; d * d <= x; d++) {
            if (x % d == 0) {
                return false;
            }
        }
        return true;
    }
}
