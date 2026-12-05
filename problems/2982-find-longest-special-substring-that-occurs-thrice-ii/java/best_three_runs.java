class Solution {
    public int maximumLength(String s) {
        int[][] top = new int[26][3]; // the 3 longest runs of each letter, longest first
        int i = 0;
        while (i < s.length()) {
            int j = i;
            while (j < s.length() && s.charAt(j) == s.charAt(i)) {
                j++;
            }
            int[] t = top[s.charAt(i) - 'a'];
            int len = j - i;
            if (len > t[0]) {
                t[2] = t[1];
                t[1] = t[0];
                t[0] = len;
            } else if (len > t[1]) {
                t[2] = t[1];
                t[1] = len;
            } else if (len > t[2]) {
                t[2] = len;
            }
            i = j;
        }
        int best = 0;
        for (int[] t : top) {
            int a = t[0];
            int b = t[1];
            int c = t[2];
            best = Math.max(best, Math.max(a - 2, Math.max(Math.min(a - 1, b), c)));
        }
        return best > 0 ? best : -1;
    }
}
