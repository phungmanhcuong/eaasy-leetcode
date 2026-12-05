class Solution {
    public int eliminateMaximum(int[] dist, int[] speed) {
        int n = dist.length;
        int[] arrive = new int[n]; // the minute each monster reaches the city (rounded up)
        for (int i = 0; i < n; i++) {
            arrive[i] = (dist[i] + speed[i] - 1) / speed[i];
        }
        Arrays.sort(arrive);
        for (int i = 0; i < n; i++) {
            if (arrive[i] <= i) {
                return i; // the weapon is only ready again at minute i: too late
            }
        }
        return n;
    }
}
