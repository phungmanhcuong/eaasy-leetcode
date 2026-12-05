class Solution {
    public int[] numMovesStonesII(int[] stones) {
        int[] s = stones.clone();
        Arrays.sort(s);
        int n = s.length;
        // maximum: the first move jumps over one outer gap, which is lost; all other free cells are used one by one
        int freeWithoutLeftGap = s[n - 1] - s[1] - (n - 2);
        int freeWithoutRightGap = s[n - 2] - s[0] - (n - 2);
        int most = Math.max(freeWithoutLeftGap, freeWithoutRightGap);
        // minimum: slide a window of n consecutive positions and count the stones already inside
        int fewest = n;
        int left = 0;
        for (int right = 0; right < n; right++) {
            while (s[right] - s[left] + 1 > n) {
                left++;
            }
            int inside = right - left + 1;
            if (inside == n - 1 && s[right] - s[left] + 1 == n - 1) {
                // n - 1 stones already consecutive and the last one outside: it cannot simply be placed next to
                // them (it would still be an endpoint), so two moves are needed
                fewest = Math.min(fewest, 2);
            } else {
                fewest = Math.min(fewest, n - inside);
            }
        }
        return new int[] {fewest, most};
    }
}
