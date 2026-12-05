class Solution {
    public int[] constructArray(int n, int k) {
        int[] res = new int[n];
        int lo = 1;
        int hi = k + 1;
        int idx = 0;
        while (lo <= hi) { // the numbers 1 .. k + 1, alternately from the bottom and from the top
            res[idx++] = lo++;
            if (lo <= hi) {
                res[idx++] = hi--;
            }
        }
        for (int v = k + 2; v <= n; v++) {
            res[idx++] = v; // the rest ascending: differences of 1 (and one difference already used)
        }
        return res;
    }
}
