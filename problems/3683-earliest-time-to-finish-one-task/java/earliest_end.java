class Solution {
    public int earliestTime(int[][] tasks) {
        int best = Integer.MAX_VALUE;
        for (int[] t : tasks) {
            best = Math.min(best, t[0] + t[1]); // this task's end time
        }
        return best;
    }
}
