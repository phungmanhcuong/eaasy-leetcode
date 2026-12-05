class Solution {
    // NEIGHBOURS[i]: the positions adjacent to position i in the 2 x 3 board written row by row
    private static final int[][] NEIGHBOURS = {{1, 3}, {0, 2, 4}, {1, 5}, {0, 4}, {1, 3, 5}, {2, 4}};

    public int slidingPuzzle(int[][] board) {
        StringBuilder sb = new StringBuilder();
        for (int[] row : board) {
            for (int x : row) {
                sb.append(x);
            }
        }
        String start = sb.toString();
        String goal = "123450";
        Set<String> seen = new HashSet<>();
        seen.add(start);
        Deque<String> queue = new ArrayDeque<>();
        queue.add(start);
        for (int moves = 0; !queue.isEmpty(); moves++) {
            for (int i = queue.size(); i > 0; i--) {
                String cur = queue.poll();
                if (cur.equals(goal)) {
                    return moves;
                }
                int zero = cur.indexOf('0');
                for (int next : NEIGHBOURS[zero]) {
                    char[] chars = cur.toCharArray();
                    chars[zero] = chars[next]; // slide the neighbouring tile into the blank
                    chars[next] = '0';
                    String state = new String(chars);
                    if (seen.add(state)) {
                        queue.add(state);
                    }
                }
            }
        }
        return -1;
    }
}
