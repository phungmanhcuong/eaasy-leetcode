class Solution {
    private int best;

    public int distributeCookies(int[] cookies, int k) {
        best = Integer.MAX_VALUE;
        give(cookies, 0, new int[k]);
        return best;
    }

    private void give(int[] cookies, int i, int[] total) {
        if (i == cookies.length) {
            int worst = 0;
            for (int t : total) {
                worst = Math.max(worst, t);
            }
            best = Math.min(best, worst);
            return;
        }
        Set<Integer> tried = new HashSet<>();
        for (int c = 0; c < total.length; c++) {
            if (!tried.add(total[c]) || total[c] + cookies[i] >= best) {
                continue; // a child with the same total gives the same result; or this branch cannot win
            }
            total[c] += cookies[i];
            give(cookies, i + 1, total);
            total[c] -= cookies[i];
        }
    }
}
