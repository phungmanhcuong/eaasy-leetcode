class Solution {
    public int minTaps(int n, int[] ranges) {
        int[] reach = new int[n + 1]; // reach[x]: farthest point covered by a tap whose area starts at x
        for (int i = 0; i <= n; i++) {
            int left = Math.max(0, i - ranges[i]);
            reach[left] = Math.max(reach[left], Math.min(n, i + ranges[i]));
        }
        int taps = 0;
        int coveredTo = 0; // the chosen taps water [0, coveredTo]
        int farthest = 0;
        for (int x = 0; x < n; x++) {
            farthest = Math.max(farthest, reach[x]);
            if (farthest <= x) {
                return -1; // nothing waters the stretch just after x
            }
            if (x == coveredTo) {
                taps++; // open the tap that reaches farthest
                coveredTo = farthest;
            }
        }
        return taps;
    }
}
