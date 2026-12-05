class Solution {
    public int countCoveredBuildings(int n, int[][] buildings) {
        int[] minY = new int[n + 1];
        int[] maxY = new int[n + 1]; // by x: the lowest and highest y
        int[] minX = new int[n + 1];
        int[] maxX = new int[n + 1]; // by y: the lowest and highest x
        Arrays.fill(minY, Integer.MAX_VALUE);
        Arrays.fill(minX, Integer.MAX_VALUE);
        for (int[] b : buildings) {
            int x = b[0];
            int y = b[1];
            minY[x] = Math.min(minY[x], y);
            maxY[x] = Math.max(maxY[x], y);
            minX[y] = Math.min(minX[y], x);
            maxX[y] = Math.max(maxX[y], x);
        }
        int count = 0;
        for (int[] b : buildings) {
            int x = b[0];
            int y = b[1];
            if (minY[x] < y && y < maxY[x] && minX[y] < x && x < maxX[y]) { // a building on all four sides
                count++;
            }
        }
        return count;
    }
}
