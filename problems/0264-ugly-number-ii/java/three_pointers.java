class Solution {
    public int nthUglyNumber(int n) {
        int[] ugly = new int[n];
        ugly[0] = 1;
        int i2 = 0; // ugly[i2] * 2 is the next candidate from the "times 2" stream
        int i3 = 0;
        int i5 = 0;
        for (int k = 1; k < n; k++) {
            int next = Math.min(ugly[i2] * 2, Math.min(ugly[i3] * 3, ugly[i5] * 5));
            ugly[k] = next;
            // advance EVERY stream that produced this value, so that duplicates such as 6 = 2*3 = 3*2 are skipped
            if (next == ugly[i2] * 2) {
                i2++;
            }
            if (next == ugly[i3] * 3) {
                i3++;
            }
            if (next == ugly[i5] * 5) {
                i5++;
            }
        }
        return ugly[n - 1];
    }
}
