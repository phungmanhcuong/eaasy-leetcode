class Solution {
    public int distanceBetweenBusStops(int[] distance, int start, int destination) {
        int lo = Math.min(start, destination);
        int hi = Math.max(start, destination);
        int between = 0; // the stretch lo -> hi
        int total = 0;
        for (int i = 0; i < distance.length; i++) {
            total += distance[i];
            if (i >= lo && i < hi) {
                between += distance[i];
            }
        }
        return Math.min(between, total - between); // the two ways round the circle
    }
}
