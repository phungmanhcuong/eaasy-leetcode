class Solution {
    public int maxScore(int[] parent, int[] op, int[] score) {
        int n = parent.length;
        List<List<Integer>> children = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            children.add(new ArrayList<>());
        }
        for (int i = 1; i < n; i++) {
            children.get(parent[i]).add(i);
        }
        int[] order = new int[n]; // BFS order: parents before children
        int len = 0;
        order[len++] = 0;
        for (int i = 0; i < len; i++) {
            for (int c : children.get(order[i])) {
                order[len++] = c;
            }
        }
        long[] best = new long[n]; // best sum inside v's subtree when nothing above wipes it
        for (int i = n - 1; i >= 0; i--) {
            int v = order[i];
            long sum = score[v];
            long worst = Long.MAX_VALUE; // the child subtree we would most like to wipe
            for (int c : children.get(v)) {
                sum += best[c];
                worst = Math.min(worst, best[c]);
            }
            if (!children.get(v).isEmpty()) {
                if (op[v] == 1) {
                    sum -= worst; // must wipe one child: wipe the worst
                } else if (worst < 0) {
                    sum -= worst; // may wipe one: only if it helps
                }
            }
            best[v] = sum;
        }
        return (int) best[0];
    }
}
