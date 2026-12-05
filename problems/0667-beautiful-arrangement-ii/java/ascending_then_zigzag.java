class Solution {
    public int[] constructArray(int n, int k) {
        int[] res = new int[n];
        int idx = 0;
        for (int v = 1; v < n - k; v++) {
            res[idx++] = v; // 1 .. n - k - 1: differences of 1
        }
        int lo = n - k;
        int hi = n;
        while (lo <= hi) { // the last k + 1 numbers in zigzag: differences k, k - 1, ..., 1
            res[idx++] = lo++;
            if (lo <= hi) {
                res[idx++] = hi--;
            }
        }
        return res;
    }
}
