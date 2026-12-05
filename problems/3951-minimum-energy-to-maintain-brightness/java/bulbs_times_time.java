class Solution {
    public long minEnergy(int n, int brightness, int[][] intervals) {
        long perTime = (brightness + 2) / 3; // fewest bulbs that light enough positions
        int[][] sorted = intervals.clone();
        Arrays.sort(sorted, (a, b) -> Integer.compare(a[0], b[0]));
        long covered = 0; // time units inside at least one interval
        long start = -1;
        long end = -2;
        for (int[] iv : sorted) {
            if (iv[0] > end + 1) { // a gap: close the current block
                covered += end - start + 1;
                start = iv[0];
                end = iv[1];
            } else {
                end = Math.max(end, iv[1]);
            }
        }
        covered += end - start + 1;
        return covered * perTime;
    }
}
