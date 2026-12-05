class Solution {
    public int countDays(int days, int[][] meetings) {
        int[][] m = meetings.clone();
        Arrays.sort(m, (a, b) -> Integer.compare(a[0], b[0]));
        int busy = 0;
        int start = -1;
        int end = -1; // the merged block being built
        for (int[] mt : m) {
            if (mt[0] > end) { // a gap: close the current block
                busy += end - start + (start == -1 ? 0 : 1);
                start = mt[0];
                end = mt[1];
            } else {
                end = Math.max(end, mt[1]); // overlaps: extend the block
            }
        }
        busy += end - start + 1;
        return days - busy;
    }
}
