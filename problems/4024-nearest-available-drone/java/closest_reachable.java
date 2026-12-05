class Solution {
    public int nearestDrone(int[][] drones, int[] target) {
        int best = -1;
        int bestDist = Integer.MAX_VALUE;
        for (int i = 0; i < drones.length; i++) {
            int d = Math.abs(drones[i][0] - target[0]) + Math.abs(drones[i][1] - target[1]);
            if (d <= drones[i][2] && d < bestDist) { // reachable, and strictly closer
                best = i;
                bestDist = d;
            }
        }
        return best;
    }
}
