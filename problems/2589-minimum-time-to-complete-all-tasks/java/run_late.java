class Solution {
    public int findMinimumTime(int[][] tasks) {
        int[][] t = tasks.clone();
        Arrays.sort(t, (a, b) -> a[1] - b[1]); // earliest deadline first
        boolean[] on = new boolean[2001]; // seconds when the computer runs
        int total = 0;
        for (int[] task : t) {
            int need = task[2];
            for (int s = task[0]; s <= task[1]; s++) {
                if (on[s]) {
                    need--; // already running: this task can share the second
                }
            }
            for (int s = task[1]; s >= task[0] && need > 0; s--) { // switch on the latest free seconds
                if (!on[s]) {
                    on[s] = true;
                    need--;
                    total++;
                }
            }
        }
        return total;
    }
}
