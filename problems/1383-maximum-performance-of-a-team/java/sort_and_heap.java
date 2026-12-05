class Solution {
    public int maxPerformance(int n, int[] speed, int[] efficiency, int k) {
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> efficiency[b] - efficiency[a]); // most efficient first
        PriorityQueue<Integer> speeds = new PriorityQueue<>(); // the chosen speeds, smallest on top
        long speedSum = 0;
        long best = 0;
        for (int i : order) {
            speeds.add(speed[i]);
            speedSum += speed[i];
            if (speeds.size() > k) {
                speedSum -= speeds.poll(); // keep only the k fastest
            }
            // engineer i has the lowest efficiency in the team, so it sets the team's efficiency
            best = Math.max(best, speedSum * efficiency[i]);
        }
        return (int) (best % 1_000_000_007);
    }
}
