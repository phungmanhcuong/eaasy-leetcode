class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> position[b] - position[a]); // nearest to the target first
        int fleets = 0;
        double slowest = 0; // arrival time of the fleet directly ahead
        for (int i : order) {
            double time = (double) (target - position[i]) / speed[i]; // if nothing were in the way
            if (time > slowest) {
                fleets++; // it cannot catch the fleet ahead: it leads a new fleet
                slowest = time;
            } // otherwise it catches up and travels at the fleet's pace
        }
        return fleets;
    }
}
