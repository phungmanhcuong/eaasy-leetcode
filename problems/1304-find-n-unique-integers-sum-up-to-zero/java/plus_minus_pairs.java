class Solution {
    public int[] sumZero(int n) {
        int[] res = new int[n]; // a leftover cell stays 0 when n is odd
        for (int i = 0; i + 1 < n; i += 2) {
            res[i] = i / 2 + 1; // a pair that cancels: k and -k
            res[i + 1] = -(i / 2 + 1);
        }
        return res;
    }
}
