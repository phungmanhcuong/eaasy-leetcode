class Solution {
    public int removeStones(int[][] stones) {
        int n = stones.length;
        Map<Integer, List<Integer>> byRow = new HashMap<>();
        Map<Integer, List<Integer>> byCol = new HashMap<>();
        for (int i = 0; i < n; i++) {
            byRow.computeIfAbsent(stones[i][0], k -> new ArrayList<>()).add(i);
            byCol.computeIfAbsent(stones[i][1], k -> new ArrayList<>()).add(i);
        }
        boolean[] seen = new boolean[n];
        Set<Integer> rowsDone = new HashSet<>();
        Set<Integer> colsDone = new HashSet<>();
        int components = 0;
        for (int start = 0; start < n; start++) {
            if (seen[start]) {
                continue;
            }
            components++;
            Deque<Integer> stack = new ArrayDeque<>();
            stack.push(start);
            seen[start] = true;
            while (!stack.isEmpty()) {
                int i = stack.pop();
                if (rowsDone.add(stones[i][0])) { // expand each row and each column only once
                    for (int j : byRow.get(stones[i][0])) {
                        if (!seen[j]) {
                            seen[j] = true;
                            stack.push(j);
                        }
                    }
                }
                if (colsDone.add(stones[i][1])) {
                    for (int j : byCol.get(stones[i][1])) {
                        if (!seen[j]) {
                            seen[j] = true;
                            stack.push(j);
                        }
                    }
                }
            }
        }
        return n - components;
    }
}
