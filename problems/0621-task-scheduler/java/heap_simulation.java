class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] count = new int[26];
        for (char t : tasks) {
            count[t - 'A']++;
        }
        PriorityQueue<Integer> ready = new PriorityQueue<>(Collections.reverseOrder()); // remaining copies per type
        for (int c : count) {
            if (c > 0) {
                ready.add(c);
            }
        }
        Deque<int[]> cooling = new ArrayDeque<>(); // {remaining copies, time when available again}
        int time = 0;
        while (!ready.isEmpty() || !cooling.isEmpty()) {
            time++;
            if (!ready.isEmpty()) {
                int left = ready.poll() - 1; // run the type with the most copies left
                if (left > 0) {
                    cooling.add(new int[] {left, time + n});
                }
            }
            if (!cooling.isEmpty() && cooling.peek()[1] == time) {
                ready.add(cooling.poll()[0]); // its cooldown ends with this time unit
            }
        }
        return time;
    }
}
