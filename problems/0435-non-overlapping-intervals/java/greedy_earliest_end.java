class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int[][] sorted = intervals.clone();
        Arrays.sort(sorted, (a, b) -> Integer.compare(a[1], b[1])); // earliest end first
        int kept = 0;
        int lastEnd = Integer.MIN_VALUE;
        for (int[] iv : sorted) {
            if (iv[0] >= lastEnd) { // starts when or after the last kept interval ends
                kept++;
                lastEnd = iv[1];
            }
        }
        return sorted.length - kept;
    }
}
