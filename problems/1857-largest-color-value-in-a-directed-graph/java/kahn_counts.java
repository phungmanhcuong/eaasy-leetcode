class Solution {
    public int largestPathValue(String colors, int[][] edges) {
        int n = colors.length();
        List<List<Integer>> out = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            out.add(new ArrayList<>());
        }
        int[] inDegree = new int[n];
        for (int[] e : edges) {
            out.get(e[0]).add(e[1]);
            inDegree[e[1]]++;
        }
        int[][] best = new int[n][26]; // best[v][c]: most nodes of colour c on a path ending at v
        Deque<Integer> queue = new ArrayDeque<>();
        for (int v = 0; v < n; v++) {
            if (inDegree[v] == 0) {
                queue.add(v);
            }
        }
        int seen = 0;
        int answer = 0;
        while (!queue.isEmpty()) {
            int v = queue.poll();
            seen++;
            best[v][colors.charAt(v) - 'a']++; // count v itself
            answer = Math.max(answer, best[v][colors.charAt(v) - 'a']);
            for (int u : out.get(v)) {
                for (int c = 0; c < 26; c++) {
                    best[u][c] = Math.max(best[u][c], best[v][c]); // extend the path to u
                }
                if (--inDegree[u] == 0) {
                    queue.add(u);
                }
            }
        }
        return seen < n ? -1 : answer; // some node never freed: there is a cycle
    }
}
