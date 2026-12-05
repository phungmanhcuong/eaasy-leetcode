class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> out = new HashMap<>(); // unused edges leaving each node
        Map<Integer, Integer> balance = new HashMap<>(); // outgoing minus incoming
        for (int[] p : pairs) {
            out.computeIfAbsent(p[0], k -> new ArrayDeque<>()).push(p[1]);
            balance.merge(p[0], 1, Integer::sum);
            balance.merge(p[1], -1, Integer::sum);
        }
        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> e : balance.entrySet()) {
            if (e.getValue() == 1) {
                start = e.getKey(); // the path must start here
            }
        }
        List<Integer> route = new ArrayList<>(); // nodes in reverse order
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);
        while (!stack.isEmpty()) {
            Deque<Integer> edges = out.get(stack.peek());
            if (edges != null && !edges.isEmpty()) {
                stack.push(edges.pop()); // keep walking along unused edges
            } else {
                route.add(stack.pop()); // stuck: this node is final in what remains
            }
        }
        int[][] res = new int[pairs.length][];
        for (int i = 0; i < pairs.length; i++) {
            int a = route.get(route.size() - 1 - i);
            int b = route.get(route.size() - 2 - i);
            res[i] = new int[] {a, b};
        }
        return res;
    }
}
