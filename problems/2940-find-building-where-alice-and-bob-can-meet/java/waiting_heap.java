class Solution {
    public int[] leftmostBuildingQueries(int[] heights, int[][] queries) {
        int n = heights.length;
        int[] res = new int[queries.length];
        List<List<int[]>> startAt = new ArrayList<>(); // queries that start waiting after building b
        for (int i = 0; i < n; i++) {
            startAt.add(new ArrayList<>());
        }
        for (int q = 0; q < queries.length; q++) {
            int a = Math.min(queries[q][0], queries[q][1]);
            int b = Math.max(queries[q][0], queries[q][1]);
            if (a == b || heights[a] < heights[b]) {
                res[q] = b; // same building, or Alice walks right to Bob's
            } else {
                res[q] = -1;
                startAt.get(b).add(new int[] {heights[a], q}); // need a building taller than heights[a]
            }
        }
        PriorityQueue<int[]> waiting = new PriorityQueue<>((x, y) -> Integer.compare(x[0], y[0]));
        for (int j = 0; j < n; j++) {
            while (!waiting.isEmpty() && waiting.peek()[0] < heights[j]) {
                res[waiting.poll()[1]] = j; // the first taller building to the right
            }
            waiting.addAll(startAt.get(j));
        }
        return res;
    }
}
