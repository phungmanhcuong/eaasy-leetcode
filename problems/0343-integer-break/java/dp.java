class Solution {
    public int integerBreak(int n) {
        int[] best = new int[n + 1]; // best[i]: largest product from breaking i into at least two parts
        best[1] = 1;
        for (int i = 2; i <= n; i++) {
            for (int first = 1; first < i; first++) {
                int rest = i - first;
                // the remainder is either kept whole or broken further
                best[i] = Math.max(best[i], first * Math.max(rest, best[rest]));
            }
        }
        return best[n];
    }
}
