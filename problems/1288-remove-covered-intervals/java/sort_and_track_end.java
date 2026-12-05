class Solution {
    public int removeCoveredIntervals(int[][] intervals) {
        int[][] sorted = intervals.clone();
        // by start; for equal starts the longer interval first, so it can cover the shorter ones
        Arrays.sort(sorted, (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(b[1], a[1]));
        int kept = 0;
        int farthest = Integer.MIN_VALUE; // largest end among the intervals seen so far
        for (int[] in : sorted) {
            if (in[1] > farthest) {
                kept++; // it sticks out past everything before it: not covered
                farthest = in[1];
            }
        }
        return kept;
    }
}
