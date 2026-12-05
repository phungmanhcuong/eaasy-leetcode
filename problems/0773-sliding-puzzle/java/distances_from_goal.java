class Solution {
    private static final int[][] NEIGHBOURS = {{1, 3}, {0, 2, 4}, {1, 5}, {0, 4}, {1, 3, 5}, {2, 4}};
    private static final Map<String, Integer> DISTANCE = new HashMap<>(); // moves needed from every solvable board

    static {
        // moves are reversible: the distance from the goal equals the distance to the goal
        DISTANCE.put("123450", 0);
        Deque<String> queue = new ArrayDeque<>();
        queue.add("123450");
        while (!queue.isEmpty()) {
            String cur = queue.poll();
            int zero = cur.indexOf('0');
            for (int next : NEIGHBOURS[zero]) {
                char[] chars = cur.toCharArray();
                chars[zero] = chars[next];
                chars[next] = '0';
                String state = new String(chars);
                if (!DISTANCE.containsKey(state)) {
                    DISTANCE.put(state, DISTANCE.get(cur) + 1);
                    queue.add(state);
                }
            }
        }
    }

    public int slidingPuzzle(int[][] board) {
        StringBuilder sb = new StringBuilder();
        for (int[] row : board) {
            for (int x : row) {
                sb.append(x);
            }
        }
        return DISTANCE.getOrDefault(sb.toString(), -1); // absent: the board cannot be solved
    }
}
