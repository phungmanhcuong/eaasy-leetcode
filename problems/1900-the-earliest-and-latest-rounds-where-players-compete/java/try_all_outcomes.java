class Solution {
    private final Map<Integer, int[]> memo = new HashMap<>();

    public int[] earliestAndLatest(int n, int firstPlayer, int secondPlayer) {
        return solve(n, firstPlayer, secondPlayer);
    }

    /** {earliest, latest} round in which players at positions a < b (from 1) meet, with n players left. */
    private int[] solve(int n, int a, int b) {
        if (a + b == n + 1) {
            return new int[] {1, 1}; // they face each other this round
        }
        int key = (n * 32 + a) * 32 + b;
        int[] cached = memo.get(key);
        if (cached != null) {
            return cached;
        }
        int matches = n / 2;
        List<Integer> free = new ArrayList<>(); // matches between two other players: either may win
        for (int i = 1; i <= matches; i++) {
            int j = n + 1 - i;
            if (i != a && i != b && j != a && j != b) {
                free.add(i);
            }
        }
        int best = Integer.MAX_VALUE;
        int worst = 0;
        for (int mask = 0; mask < (1 << free.size()); mask++) {
            boolean[] wins = new boolean[n + 1];
            for (int i = 1; i <= matches; i++) {
                int j = n + 1 - i;
                if (i == a || i == b || j == a || j == b) {
                    wins[i == a || i == b ? i : j] = true; // the two stars always win
                }
            }
            for (int f = 0; f < free.size(); f++) {
                int i = free.get(f);
                wins[(mask >> f & 1) == 1 ? i : n + 1 - i] = true;
            }
            if (n % 2 == 1) {
                wins[(n + 1) / 2] = true; // the middle player goes through
            }
            int na = 0;
            int nb = 0;
            int pos = 0;
            for (int p = 1; p <= n; p++) { // winners keep their order
                if (wins[p]) {
                    pos++;
                    if (p == a) {
                        na = pos;
                    }
                    if (p == b) {
                        nb = pos;
                    }
                }
            }
            int[] r = solve((n + 1) / 2, na, nb);
            best = Math.min(best, r[0] + 1);
            worst = Math.max(worst, r[1] + 1);
        }
        int[] res = {best, worst};
        memo.put(key, res);
        return res;
    }
}
