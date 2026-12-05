class Solution {
    public int minimumTime(int n, int[][] relations, int[] time) {
        List<List<Integer>> next = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            next.add(new ArrayList<>());
        }
        int[] waiting = new int[n]; // prerequisites not yet finished
        for (int[] r : relations) {
            next.get(r[0] - 1).add(r[1] - 1);
            waiting[r[1] - 1]++;
        }
        int[] start = new int[n]; // the earliest start: when the last prerequisite finishes
        Deque<Integer> ready = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (waiting[i] == 0) {
                ready.add(i);
            }
        }
        int answer = 0;
        while (!ready.isEmpty()) {
            int v = ready.poll();
            int finish = start[v] + time[v];
            answer = Math.max(answer, finish);
            for (int u : next.get(v)) {
                start[u] = Math.max(start[u], finish);
                if (--waiting[u] == 0) {
                    ready.add(u);
                }
            }
        }
        return answer;
    }
}
