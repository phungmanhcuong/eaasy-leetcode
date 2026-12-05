class Solution {
    public int[] queryResults(int limit, int[][] queries) {
        Map<Integer, Integer> colourOf = new HashMap<>(); // ball -> colour
        Map<Integer, Integer> balls = new HashMap<>(); // colour -> how many balls have it
        int[] res = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int ball = queries[i][0];
            int colour = queries[i][1];
            Integer old = colourOf.put(ball, colour);
            if (old != null && balls.merge(old, -1, Integer::sum) == 0) {
                balls.remove(old); // nobody has the old colour any more
            }
            balls.merge(colour, 1, Integer::sum);
            res[i] = balls.size();
        }
        return res;
    }
}
