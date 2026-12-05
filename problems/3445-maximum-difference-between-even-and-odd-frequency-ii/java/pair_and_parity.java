class Solution {
    public int maxDifference(String s, int k) {
        int n = s.length();
        int best = Integer.MIN_VALUE;
        for (char a = '0'; a <= '4'; a++) {
            for (char b = '0'; b <= '4'; b++) {
                if (a == b) {
                    continue;
                }
                int[] ca = new int[n + 1]; // ca[i]: count of a in s[0 .. i-1]
                int[] cb = new int[n + 1];
                for (int i = 0; i < n; i++) {
                    ca[i + 1] = ca[i] + (s.charAt(i) == a ? 1 : 0);
                    cb[i + 1] = cb[i] + (s.charAt(i) == b ? 1 : 0);
                }
                int[] low = new int[4]; // low[pa * 2 + pb]: smallest ca - cb at an allowed start
                Arrays.fill(low, Integer.MAX_VALUE);
                int l = 0;
                for (int r = k; r <= n; r++) {
                    while (l <= r - k && cb[l] < cb[r]) { // long enough, and b appears in (l, r]
                        int key = (ca[l] & 1) * 2 + (cb[l] & 1);
                        low[key] = Math.min(low[key], ca[l] - cb[l]);
                        l++;
                    }
                    int need = ((ca[r] & 1) ^ 1) * 2 + (cb[r] & 1); // a odd, b even inside
                    if (low[need] != Integer.MAX_VALUE) {
                        best = Math.max(best, ca[r] - cb[r] - low[need]);
                    }
                }
            }
        }
        return best;
    }
}
