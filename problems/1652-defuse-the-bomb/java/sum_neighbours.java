class Solution {
    public int[] decrypt(int[] code, int k) {
        int n = code.length;
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int step = 1; step <= Math.abs(k); step++) {
                int j = k > 0 ? i + step : i - step; // the next k, or the previous |k|
                sum += code[((j % n) + n) % n]; // wrap around the circle
            }
            res[i] = sum;
        }
        return res;
    }
}
