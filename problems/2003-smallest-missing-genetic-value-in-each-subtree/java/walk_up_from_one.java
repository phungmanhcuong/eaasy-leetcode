class Solution {
    public int[] smallestMissingValueSubtree(int[] parents, int[] nums) {
        int n = parents.length;
        int[] res = new int[n];
        Arrays.fill(res, 1); // a subtree without the value 1 is missing 1
        int start = -1;
        for (int i = 0; i < n; i++) {
            if (nums[i] == 1) {
                start = i;
            }
        }
        if (start == -1) {
            return res;
        }
        List<List<Integer>> children = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            children.add(new ArrayList<>());
        }
        for (int i = 1; i < n; i++) {
            children.get(parents[i]).add(i);
        }
        boolean[] present = new boolean[100_002];
        boolean[] visited = new boolean[n];
        int missing = 1;
        for (int v = start; v != -1; v = parents[v]) { // only the node with 1 and its ancestors can do better
            Deque<Integer> stack = new ArrayDeque<>();
            stack.push(v);
            while (!stack.isEmpty()) { // add the part of v's subtree not seen yet
                int u = stack.pop();
                if (visited[u]) {
                    continue;
                }
                visited[u] = true;
                present[nums[u]] = true;
                for (int c : children.get(u)) {
                    stack.push(c);
                }
            }
            while (present[missing]) {
                missing++; // only ever moves up: subtrees only grow as we climb
            }
            res[v] = missing;
        }
        return res;
    }
}
