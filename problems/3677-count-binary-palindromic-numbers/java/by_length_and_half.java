class Solution {
    public int countBinaryPalindromes(long n) {
        if (n == 0) {
            return 1; // just 0
        }
        int len = 64 - Long.numberOfLeadingZeros(n);
        long count = 1; // the number 0
        for (int l = 1; l < len; l++) {
            count += 1L << ((l + 1) / 2 - 1); // first bit is 1, the rest of the half is free
        }
        int half = (len + 1) / 2;
        long prefix = n >> (len - half); // n's own first half
        count += prefix - (1L << (half - 1)); // smaller halves give palindromes below n
        if (mirror(prefix, len) <= n) {
            count++; // the palindrome from n's own half
        }
        return (int) count;
    }

    private long mirror(long prefix, int len) {
        long result = prefix;
        long rest = len % 2 == 1 ? prefix >> 1 : prefix; // the middle bit is not repeated
        for (int i = 0; i < len / 2; i++) {
            result = result << 1 | (rest & 1);
            rest >>= 1;
        }
        return result;
    }
}
