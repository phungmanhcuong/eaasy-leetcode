class Solution {
    public int[] getOrder(int[][] tasks) {
        int n = tasks.length;
        Integer[] byArrival = new Integer[n];
        for (int i = 0; i < n; i++) {
            byArrival[i] = i;
        }
        Arrays.sort(byArrival, (a, b) -> tasks[a][0] - tasks[b][0]);
        // waiting tasks: shortest first, then the smaller index
        PriorityQueue<Integer> ready = new PriorityQueue<>(
            (a, b) -> tasks[a][1] != tasks[b][1] ? tasks[a][1] - tasks[b][1] : a - b);
        int[] order = new int[n];
        long time = 0;
        int next = 0;
        for (int done = 0; done < n; done++) {
            if (ready.isEmpty() && time < tasks[byArrival[next]][0]) {
                time = tasks[byArrival[next]][0]; // nothing waiting: the CPU idles until the next arrival
            }
            while (next < n && tasks[byArrival[next]][0] <= time) {
                ready.add(byArrival[next++]);
            }
            int task = ready.poll();
            order[done] = task;
            time += tasks[task][1];
        }
        return order;
    }
}
