class Solution {
    public int minGroups(int[][] intervals) {
        int n = intervals.length;
        int[] starts = new int[n];
        int[] ends = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);
        int open = 0;
        int best = 0;
        int j = 0;
        for (int s : starts) {
            while (ends[j] < s) { // these intervals ended strictly before this start
                j++;
                open--;
            }
            open++;
            best = Math.max(best, open);
        }
        return best;
    }
}
