class Solution {
    public int findKthNumber(int n, int k) {
        long cur = 1; // the current number: the first in dictionary order
        k--; // steps still to make
        while (k > 0) {
            long size = countUnder(cur, n); // numbers in the subtree of cur (cur itself included)
            if (size <= k) {
                k -= size; // the answer is not below cur: skip the whole subtree
                cur++; // next sibling
            } else {
                k--; // the answer is below cur: step onto its first child
                cur *= 10;
            }
        }
        return (int) cur;
    }

    /** How many numbers in 1..n start with the digits of prefix. */
    private long countUnder(long prefix, long n) {
        long count = 0;
        long first = prefix; // on each level the numbers with this prefix form the range [first, next)
        long next = prefix + 1;
        while (first <= n) {
            count += Math.min(n + 1, next) - first; // the level may be cut off by n
            first *= 10;
            next *= 10;
        }
        return count;
    }
}
