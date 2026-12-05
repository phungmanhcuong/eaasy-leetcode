class Solution {
    public int maximumWhiteTiles(int[][] tiles, int carpetLen) {
        int[][] t = tiles.clone();
        Arrays.sort(t, (a, b) -> a[0] - b[0]);
        int best = 0;
        int covered = 0; // tiles of the ranges i..j-1, which lie fully under the carpet
        int j = 0;
        for (int i = 0; i < t.length; i++) { // the carpet starts at t[i][0]
            int end = t[i][0] + carpetLen - 1;
            while (j < t.length && t[j][1] <= end) {
                covered += t[j][1] - t[j][0] + 1;
                j++;
            }
            int partial = j < t.length ? Math.max(0, end - t[j][0] + 1) : 0; // the next range, cut off
            best = Math.max(best, covered + partial);
            if (j > i) {
                covered -= t[i][1] - t[i][0] + 1; // range i leaves as the carpet moves on
            } else {
                j = i + 1; // range i was only partly covered
            }
        }
        return best;
    }
}
