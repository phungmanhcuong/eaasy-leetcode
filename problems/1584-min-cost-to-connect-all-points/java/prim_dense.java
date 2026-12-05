class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        int[] cheapest = new int[n]; // cheapest link from each point to the tree built so far
        Arrays.fill(cheapest, Integer.MAX_VALUE);
        boolean[] inTree = new boolean[n];
        cheapest[0] = 0;
        int total = 0;
        for (int step = 0; step < n; step++) {
            int next = -1;
            for (int i = 0; i < n; i++) { // the closest point not in the tree yet
                if (!inTree[i] && (next == -1 || cheapest[i] < cheapest[next])) {
                    next = i;
                }
            }
            inTree[next] = true;
            total += cheapest[next];
            for (int i = 0; i < n; i++) { // the new point may give others a cheaper link
                if (!inTree[i]) {
                    int d = Math.abs(points[i][0] - points[next][0]) + Math.abs(points[i][1] - points[next][1]);
                    cheapest[i] = Math.min(cheapest[i], d);
                }
            }
        }
        return total;
    }
}
