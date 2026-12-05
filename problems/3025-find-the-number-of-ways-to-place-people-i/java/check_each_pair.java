class Solution {
    public int numberOfPairs(int[][] points) {
        int n = points.length;
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int[] a = points[i];
                int[] b = points[j];
                if (i == j || a[0] > b[0] || a[1] < b[1]) {
                    continue; // A must be left of (or above) B and not lower
                }
                boolean empty = true;
                for (int t = 0; t < n && empty; t++) {
                    int[] c = points[t];
                    if (t != i && t != j && a[0] <= c[0] && c[0] <= b[0] && b[1] <= c[1] && c[1] <= a[1]) {
                        empty = false; // another point inside the rectangle (or on its border)
                    }
                }
                if (empty) {
                    count++;
                }
            }
        }
        return count;
    }
}
