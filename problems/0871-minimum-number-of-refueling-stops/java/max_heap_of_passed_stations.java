class Solution {
    public int minRefuelStops(int target, int startFuel, int[][] stations) {
        PriorityQueue<Integer> passed = new PriorityQueue<>(Collections.reverseOrder()); // fuel of stations driven past
        long reach = startFuel; // farthest position reachable with the fuel taken so far
        int stops = 0;
        int i = 0;
        while (reach < target) {
            while (i < stations.length && stations[i][0] <= reach) {
                passed.add(stations[i][1]); // within reach: an option, not yet a stop
                i++;
            }
            if (passed.isEmpty()) {
                return -1; // stuck: nothing left to take
            }
            reach += passed.poll(); // one more stop, at the station that gives the most
            stops++;
        }
        return stops;
    }
}
