class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int[] change = new int[1001]; // change[x]: passengers boarding minus passengers leaving at stop x
        for (int[] trip : trips) {
            change[trip[1]] += trip[0];
            change[trip[2]] -= trip[0]; // the seats are free again at the destination
        }
        int load = 0;
        for (int x = 0; x <= 1000; x++) {
            load += change[x];
            if (load > capacity) {
                return false;
            }
        }
        return true;
    }
}
