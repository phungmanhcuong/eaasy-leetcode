class Solution {
    public int[] circularGameLosers(int n, int k) {
        boolean[] got = new boolean[n];
        int pos = 0;
        for (int turn = 1; !got[pos]; turn++) {
            got[pos] = true;
            pos = (pos + turn * k) % n; // on turn i the ball moves i * k places
        }
        int losers = 0;
        for (boolean g : got) {
            if (!g) {
                losers++;
            }
        }
        int[] res = new int[losers];
        int j = 0;
        for (int i = 0; i < n; i++) {
            if (!got[i]) {
                res[j++] = i + 1; // friends are numbered from 1
            }
        }
        return res;
    }
}
