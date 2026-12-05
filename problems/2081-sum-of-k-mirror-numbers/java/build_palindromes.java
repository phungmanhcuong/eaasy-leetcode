class Solution {
    public long kMirror(int k, int n) {
        long sum = 0;
        int found = 0;
        for (int len = 1; ; len++) {
            int half = (len + 1) / 2; // the first half decides the whole palindrome
            long from = (long) Math.pow(10, half - 1);
            for (long first = from; first < from * 10; first++) {
                long p = first;
                for (long rest = len % 2 == 1 ? first / 10 : first; rest > 0; rest /= 10) {
                    p = p * 10 + rest % 10; // mirror the half (skip the middle digit for odd lengths)
                }
                if (isPalindromeInBase(p, k)) {
                    sum += p;
                    if (++found == n) {
                        return sum;
                    }
                }
            }
        }
    }

    private boolean isPalindromeInBase(long x, int k) {
        long reversed = 0;
        for (long v = x; v > 0; v /= k) {
            reversed = reversed * k + v % k;
        }
        return reversed == x;
    }
}
