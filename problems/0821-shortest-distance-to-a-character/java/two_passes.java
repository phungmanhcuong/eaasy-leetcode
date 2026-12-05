class Solution {
    public int[] shortestToChar(String s, char c) {
        int n = s.length();
        int[] res = new int[n];
        int last = -n; // position of the nearest c seen so far; far away at the beginning
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == c) {
                last = i;
            }
            res[i] = i - last; // distance to the nearest c on the left
        }
        last = 2 * n;
        for (int i = n - 1; i >= 0; i--) {
            if (s.charAt(i) == c) {
                last = i;
            }
            res[i] = Math.min(res[i], last - i); // ... or on the right, whichever is closer
        }
        return res;
    }
}
