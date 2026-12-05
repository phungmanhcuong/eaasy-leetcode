class Solution {
    public List<Integer> busiestServers(int k, int[] arrival, int[] load) {
        TreeSet<Integer> free = new TreeSet<>();
        for (int s = 0; s < k; s++) {
            free.add(s);
        }
        PriorityQueue<int[]> busy = new PriorityQueue<>((a, b) -> a[0] - b[0]); // {finish time, server}
        int[] handled = new int[k];
        for (int i = 0; i < arrival.length; i++) {
            int now = arrival[i];
            while (!busy.isEmpty() && busy.peek()[0] <= now) {
                free.add(busy.poll()[1]); // finished: free again
            }
            if (free.isEmpty()) {
                continue; // every server is busy: the request is dropped
            }
            Integer s = free.ceiling(i % k); // the first free server from i % k on ...
            if (s == null) {
                s = free.first(); // ... wrapping around to the start
            }
            free.remove(s);
            busy.add(new int[] {now + load[i], s});
            handled[s]++;
        }
        int most = 0;
        for (int h : handled) {
            most = Math.max(most, h);
        }
        List<Integer> res = new ArrayList<>();
        for (int s = 0; s < k; s++) {
            if (handled[s] == most) {
                res.add(s);
            }
        }
        return res;
    }
}
