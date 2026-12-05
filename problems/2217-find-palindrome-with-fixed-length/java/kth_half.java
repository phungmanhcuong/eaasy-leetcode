class Solution {
    public long[] kthPalindrome(int[] queries, int intLength) {
        int half = (intLength + 1) / 2; // the digits that decide the palindrome
        long start = 1;
        for (int i = 1; i < half; i++) {
            start *= 10;
        }
        long[] res = new long[queries.length];
        for (int q = 0; q < queries.length; q++) {
            long first = start + queries[q] - 1; // the k-th half in increasing order
            if (first >= start * 10) {
                res[q] = -1; // there are only 9 * start halves
                continue;
            }
            long p = first;
            for (long rest = intLength % 2 == 1 ? first / 10 : first; rest > 0; rest /= 10) {
                p = p * 10 + rest % 10; // mirror; the middle digit is shared for odd lengths
            }
            res[q] = p;
        }
        return res;
    }
}
