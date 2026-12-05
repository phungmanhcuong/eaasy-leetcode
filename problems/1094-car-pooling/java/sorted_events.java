class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int[][] events = new int[2 * trips.length][];
        int idx = 0;
        for (int[] trip : trips) {
            events[idx++] = new int[] {trip[1], trip[0]}; // board
            events[idx++] = new int[] {trip[2], -trip[0]}; // leave
        }
        // by position; at the same position the negative changes (leaving) come first
        Arrays.sort(events, (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));
        int load = 0;
        for (int[] e : events) {
            load += e[1];
            if (load > capacity) {
                return false;
            }
        }
        return true;
    }
}
