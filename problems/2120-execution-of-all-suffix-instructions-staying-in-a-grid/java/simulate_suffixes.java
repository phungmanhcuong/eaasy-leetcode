class Solution {
    public int[] executeInstructions(int n, int[] startPos, String s) {
        int m = s.length();
        int[] res = new int[m];
        for (int i = 0; i < m; i++) {
            int r = startPos[0];
            int c = startPos[1];
            int j = i;
            for (; j < m; j++) {
                char d = s.charAt(j);
                r += d == 'D' ? 1 : d == 'U' ? -1 : 0;
                c += d == 'R' ? 1 : d == 'L' ? -1 : 0;
                if (r < 0 || r >= n || c < 0 || c >= n) {
                    break; // this move would leave the grid
                }
            }
            res[i] = j - i;
        }
        return res;
    }
}
