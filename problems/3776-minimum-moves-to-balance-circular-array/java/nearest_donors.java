class Solution {
    public long minMoves(int[] balance) {
        int n = balance.length;
        long total = 0;
        int neg = -1;
        for (int i = 0; i < n; i++) {
            total += balance[i];
            if (balance[i] < 0) {
                neg = i;
            }
        }
        if (total < 0) {
            return -1; // not enough in total
        }
        if (neg == -1) {
            return 0;
        }
        long need = -(long) balance[neg];
        long moves = 0;
        for (int d = 1; need > 0; d++) { // closest spots first
            int a = ((neg - d) % n + n) % n;
            int b = (neg + d) % n;
            long have = balance[a] + (b != a ? balance[b] : 0); // the two spots at distance d (one if they meet)
            long take = Math.min(need, have);
            moves += take * d;
            need -= take;
        }
        return moves;
    }
}
