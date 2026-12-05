class Solution {
    public int deleteAndEarn(int[] nums) {
        int max = 0;
        for (int x : nums) {
            max = Math.max(max, x);
        }
        int[] points = new int[max + 1]; // points[v]: total earned by taking every copy of v
        for (int x : nums) {
            points[x] += x;
        }
        int skip = 0; // best total when the previous value was not taken
        int take = 0; // best total when the previous value was taken
        for (int v = 1; v <= max; v++) {
            int best = Math.max(skip, take);
            take = skip + points[v]; // taking v forbids v - 1
            skip = best;
        }
        return Math.max(skip, take);
    }
}
