class Solution {
    public int maximumScore(int[] scores, int[][] edges) {
        int n = scores.length;
        List<List<Integer>> best = new ArrayList<>(); // each node's 3 highest-scoring neighbours
        for (int i = 0; i < n; i++) {
            best.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            addNeighbour(best.get(e[0]), e[1], scores);
            addNeighbour(best.get(e[1]), e[0], scores);
        }
        int answer = -1;
        for (int[] e : edges) { // e is the middle edge b-c
            int b = e[0];
            int c = e[1];
            for (int a : best.get(b)) {
                for (int d : best.get(c)) {
                    if (a != c && d != b && a != d) { // four different nodes
                        answer = Math.max(answer, scores[a] + scores[b] + scores[c] + scores[d]);
                    }
                }
            }
        }
        return answer;
    }

    private void addNeighbour(List<Integer> list, int v, int[] scores) {
        list.add(v);
        list.sort((x, y) -> scores[y] - scores[x]);
        if (list.size() > 3) {
            list.remove(3); // the 3 best are enough to dodge the two other path nodes
        }
    }
}
