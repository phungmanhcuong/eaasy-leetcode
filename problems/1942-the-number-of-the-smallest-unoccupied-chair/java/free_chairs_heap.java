class Solution {
    public int smallestChair(int[][] times, int targetFriend) {
        int n = times.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> times[a][0] - times[b][0]); // arrival times are all different
        PriorityQueue<Integer> free = new PriorityQueue<>(); // chairs given back, smallest first
        PriorityQueue<int[]> sitting = new PriorityQueue<>((a, b) -> a[0] - b[0]); // {leave time, chair}
        int nextNew = 0; // chairs never used yet start here
        for (int f : order) {
            while (!sitting.isEmpty() && sitting.peek()[0] <= times[f][0]) {
                free.add(sitting.poll()[1]); // left by now (leaving at this moment counts)
            }
            int chair = free.isEmpty() ? nextNew++ : free.poll();
            if (f == targetFriend) {
                return chair;
            }
            sitting.add(new int[] {times[f][1], chair});
        }
        return -1;
    }
}
