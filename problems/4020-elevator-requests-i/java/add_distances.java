class Solution {
    public int elevatorRequests(int n, int[] requests) {
        int floor = 0;
        int time = 0;
        for (int r : requests) {
            time += Math.abs(r - floor); // one second per floor
            floor = r;
        }
        return time;
    }
}
