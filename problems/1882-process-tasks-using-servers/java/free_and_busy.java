class Solution {
    public int[] assignTasks(int[] servers, int[] tasks) {
        // free: lightest first, then smaller index; busy: soonest free first
        PriorityQueue<long[]> free = new PriorityQueue<>(
            (a, b) -> a[1] != b[1] ? Long.compare(a[1], b[1]) : Long.compare(a[2], b[2]));
        PriorityQueue<long[]> busy = new PriorityQueue<>((a, b) -> a[0] != b[0] ? Long.compare(a[0], b[0])
            : a[1] != b[1] ? Long.compare(a[1], b[1]) : Long.compare(a[2], b[2]));
        for (int i = 0; i < servers.length; i++) {
            free.add(new long[] {0, servers[i], i}); // {free time, weight, index}
        }
        int[] res = new int[tasks.length];
        long time = 0;
        for (int j = 0; j < tasks.length; j++) {
            time = Math.max(time, j); // task j arrives at second j
            if (free.isEmpty()) {
                time = Math.max(time, busy.peek()[0]); // wait for the first server to finish
            }
            while (!busy.isEmpty() && busy.peek()[0] <= time) {
                free.add(busy.poll());
            }
            long[] s = free.poll();
            res[j] = (int) s[2];
            s[0] = time + tasks[j];
            busy.add(s);
        }
        return res;
    }
}
