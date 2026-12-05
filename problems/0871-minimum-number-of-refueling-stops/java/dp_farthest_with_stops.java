class Solution {
    public int minRefuelStops(int target, int startFuel, int[][] stations) {
        int n = stations.length;
        long[] far = new long[n + 1]; // far[j]: farthest position reachable using exactly j stops
        far[0] = startFuel;
        for (int i = 0; i < n; i++) {
            for (int j = i; j >= 0; j--) { // downwards: a station is used at most once
                if (far[j] >= stations[i][0]) { // station i can be reached with j earlier stops
                    far[j + 1] = Math.max(far[j + 1], far[j] + stations[i][1]);
                }
            }
        }
        for (int j = 0; j <= n; j++) {
            if (far[j] >= target) {
                return j;
            }
        }
        return -1;
    }
}
