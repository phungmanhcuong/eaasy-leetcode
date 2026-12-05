class Solution {
    public int minimumEffort(int[][] tasks) {
        int[][] t = tasks.clone();
        // biggest gap between "needed to start" and "actually used" first
        Arrays.sort(t, (x, y) -> (y[1] - y[0]) - (x[1] - x[0]));
        int start = 0; // the starting energy needed so far
        int spent = 0; // energy used by the tasks done so far
        for (int[] task : t) {
            start = Math.max(start, spent + task[1]); // we must still have task[1] left at this point
            spent += task[0];
        }
        return start;
    }
}
