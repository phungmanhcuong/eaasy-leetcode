class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                diff[Math.max(0, i - lights[i])]++;
                diff[Math.min(n - 1, i + lights[i]) + 1]--; // lit from i - v to i + v
            }
        }
        int added = 0;
        int lit = 0;
        int dark = 0; // length of the current dark stretch
        for (int i = 0; i <= n; i++) {
            if (i < n) {
                lit += diff[i];
            }
            if (i < n && lit == 0) {
                dark++;
            } else {
                added += (dark + 2) / 3; // one new bulb lights 3 spots
                dark = 0;
            }
        }
        return added;
    }
}
