class Solution {
    public int[] countTasks(int[] tasks, int[] shifts) {
        int n = tasks.length;
        long[] pre = new long[n + 1]; // pre[i] = time to finish the first i tasks
        for (int i = 0; i < n; i++) {
            pre[i + 1] = pre[i] + tasks[i];
        }
        long done = 0; // work done in the current round
        int[] ans = new int[shifts.length];
        for (int j = 0; j < shifts.length; j++) {
            if (done + shifts[j] >= pre[n]) {
                done = 0; // every task finished: the rest of the shift is lost and the next round starts
                ans[j] = 0;
                continue;
            }
            done += shifts[j];
            int lo = 0;
            int hi = n;
            while (lo < hi) { // how many tasks are finished: pre[k] <= done
                int mid = (lo + hi + 1) / 2;
                if (pre[mid] <= done) {
                    lo = mid;
                } else {
                    hi = mid - 1;
                }
            }
            ans[j] = n - lo;
        }
        return ans;
    }
}
