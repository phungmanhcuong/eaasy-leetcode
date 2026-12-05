class Solution {
    public int primePalindrome(int n) {
        for (int x = n; ; x++) {
            if (x > 10_000_000 && x < 100_000_000) {
                x = 100_000_000; // every eight-digit palindrome is divisible by 11
            }
            if (isPalindrome(x) && isPrime(x)) {
                return x;
            }
        }
    }

    private boolean isPalindrome(int x) {
        int reversed = 0;
        for (int rest = x; rest > 0; rest /= 10) {
            reversed = reversed * 10 + rest % 10;
        }
        return reversed == x;
    }

    private boolean isPrime(int x) {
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
