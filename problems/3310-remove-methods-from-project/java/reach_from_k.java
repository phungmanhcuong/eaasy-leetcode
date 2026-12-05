class Solution {
    public List<Integer> remainingMethods(int n, int k, int[][] invocations) {
        List<List<Integer>> calls = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            calls.add(new ArrayList<>());
        }
        for (int[] e : invocations) {
            calls.get(e[0]).add(e[1]);
        }
        boolean[] bad = new boolean[n]; // suspicious: reachable from k
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(k);
        bad[k] = true;
        while (!stack.isEmpty()) {
            int v = stack.pop();
            for (int u : calls.get(v)) {
                if (!bad[u]) {
                    bad[u] = true;
                    stack.push(u);
                }
            }
        }
        for (int[] e : invocations) {
            if (!bad[e[0]] && bad[e[1]]) { // an outside method still needs a suspicious one
                List<Integer> all = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    all.add(i);
                }
                return all;
            }
        }
        List<Integer> keep = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (!bad[i]) {
                keep.add(i);
            }
        }
        return keep;
    }
}
