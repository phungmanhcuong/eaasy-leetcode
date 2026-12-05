class Solution {
    public int mostBooked(int n, int[][] meetings) {
        int[][] ms = meetings.clone();
        Arrays.sort(ms, (a, b) -> a[0] - b[0]); // in order of start time
        PriorityQueue<Integer> free = new PriorityQueue<>(); // free rooms, smallest number first
        for (int r = 0; r < n; r++) {
            free.add(r);
        }
        PriorityQueue<long[]> busy = new PriorityQueue<>( // {end time, room}: earliest end, then smallest room
            (a, b) -> a[0] != b[0] ? Long.compare(a[0], b[0]) : Long.compare(a[1], b[1]));
        int[] count = new int[n];
        for (int[] m : ms) {
            while (!busy.isEmpty() && busy.peek()[0] <= m[0]) {
                free.add((int) busy.poll()[1]); // these rooms are done by the time this meeting starts
            }
            if (!free.isEmpty()) {
                int room = free.poll();
                busy.add(new long[] {m[1], room});
                count[room]++;
            } else {
                long[] first = busy.poll(); // wait for the room that frees up first
                busy.add(new long[] {first[0] + (m[1] - m[0]), first[1]}); // same length, shifted later
                count[(int) first[1]]++;
            }
        }
        int best = 0;
        for (int r = 1; r < n; r++) {
            if (count[r] > count[best]) {
                best = r;
            }
        }
        return best;
    }
}
