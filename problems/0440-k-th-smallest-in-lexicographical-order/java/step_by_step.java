class Solution {
    public int findKthNumber(int n, int k) {
        long cur = 1;
        for (int step = 1; step < k; step++) { // problem 386: the successor in dictionary order
            if (cur * 10 <= n) {
                cur *= 10;
            } else {
                while (cur % 10 == 9 || cur == n) {
                    cur /= 10;
                }
                cur++;
            }
        }
        return (int) cur;
    }
}
