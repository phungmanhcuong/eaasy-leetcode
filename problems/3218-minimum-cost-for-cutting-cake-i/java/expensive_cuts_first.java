class Solution {
    public int minimumCost(int m, int n, int[] horizontalCut, int[] verticalCut) {
        int[] h = horizontalCut.clone();
        int[] v = verticalCut.clone();
        Arrays.sort(h);
        Arrays.sort(v);
        int i = h.length - 1; // most expensive first
        int j = v.length - 1;
        int rows = 1; // pieces stacked top to bottom
        int cols = 1; // pieces side by side
        int total = 0;
        while (i >= 0 || j >= 0) {
            if (j < 0 || (i >= 0 && h[i] >= v[j])) {
                total += h[i--] * cols; // a horizontal cut goes through every column of pieces
                rows++;
            } else {
                total += v[j--] * rows;
                cols++;
            }
        }
        return total;
    }
}
