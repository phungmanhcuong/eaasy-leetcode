class Solution {
    public int bestTeamScore(int[] scores, int[] ages) {
        int n = scores.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        // younger first; same age: lower score first (players of the same age never conflict)
        Arrays.sort(order, (x, y) -> ages[x] != ages[y] ? ages[x] - ages[y] : scores[x] - scores[y]);
        int[] best = new int[n]; // best[i]: highest team score whose last player (in this order) is order[i]
        int answer = 0;
        for (int i = 0; i < n; i++) {
            int si = scores[order[i]];
            best[i] = si;
            for (int j = 0; j < i; j++) {
                if (scores[order[j]] <= si) { // no conflict: the older player does not score less
                    best[i] = Math.max(best[i], best[j] + si);
                }
            }
            answer = Math.max(answer, best[i]);
        }
        return answer;
    }
}
