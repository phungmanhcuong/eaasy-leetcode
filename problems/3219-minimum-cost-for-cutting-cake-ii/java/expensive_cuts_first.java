class Solution {
    public long minimumCost(int m, int n, int[] horizontalCut, int[] verticalCut) {
        int[] h = horizontalCut.clone();
        int[] v = verticalCut.clone();
        Arrays.sort(h);
        Arrays.sort(v);
        int i = h.length - 1;
        int j = v.length - 1;
        long rows = 1;
        long cols = 1;
        long total = 0; // can pass 32 bits with 10^5 cuts
        while (i >= 0 || j >= 0) {
            if (j < 0 || (i >= 0 && h[i] >= v[j])) {
                total += h[i--] * cols;
                rows++;
            } else {
                total += v[j--] * rows;
                cols++;
            }
        }
        return total;
    }
}
