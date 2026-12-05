class Solution {
    private List<List<Integer>> richerThan; // richerThan.get(x): people directly richer than x
    private int[] quiet;
    private int[] answer;

    public int[] loudAndRich(int[][] richer, int[] quiet) {
        int n = quiet.length;
        this.quiet = quiet;
        richerThan = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            richerThan.add(new ArrayList<>());
        }
        for (int[] r : richer) {
            richerThan.get(r[1]).add(r[0]);
        }
        answer = new int[n];
        Arrays.fill(answer, -1);
        for (int i = 0; i < n; i++) {
            solve(i);
        }
        return answer;
    }

    /** The quietest person among x and everyone richer than x. */
    private int solve(int x) {
        if (answer[x] >= 0) {
            return answer[x];
        }
        answer[x] = x;
        for (int y : richerThan.get(x)) {
            int candidate = solve(y); // covers everyone richer than y as well
            if (quiet[candidate] < quiet[answer[x]]) {
                answer[x] = candidate;
            }
        }
        return answer[x];
    }
}
