class Solution {
    public int addRungs(int[] rungs, int dist) {
        int added = 0;
        int prev = 0; // the floor
        for (int r : rungs) {
            added += (r - prev - 1) / dist; // rungs needed so no step is longer than dist
            prev = r;
        }
        return added;
    }
}
