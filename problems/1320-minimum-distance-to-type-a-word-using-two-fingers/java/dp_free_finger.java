class Solution {
    public int minimumDistance(String word) {
        final int inf = Integer.MAX_VALUE / 2;
        // best[f]: least total distance so far when one finger is on the last typed letter
        // and the other finger is on key f (26 = not placed yet, which is free)
        int[] best = new int[27];
        Arrays.fill(best, inf);
        best[26] = 0;
        for (int i = 1; i < word.length(); i++) {
            int prev = word.charAt(i - 1) - 'A';
            int cur = word.charAt(i) - 'A';
            int[] next = new int[27];
            Arrays.fill(next, inf);
            for (int f = 0; f < 27; f++) {
                if (best[f] >= inf) {
                    continue;
                }
                // the finger on prev types cur; the other finger stays on f
                next[f] = Math.min(next[f], best[f] + dist(prev, cur));
                // the other finger types cur; the finger on prev becomes the "other" one
                next[prev] = Math.min(next[prev], best[f] + (f == 26 ? 0 : dist(f, cur)));
            }
            best = next;
        }
        int answer = inf;
        for (int v : best) {
            answer = Math.min(answer, v);
        }
        return answer;
    }

    private int dist(int a, int b) {
        return Math.abs(a / 6 - b / 6) + Math.abs(a % 6 - b % 6); // the keyboard has 6 columns
    }
}
