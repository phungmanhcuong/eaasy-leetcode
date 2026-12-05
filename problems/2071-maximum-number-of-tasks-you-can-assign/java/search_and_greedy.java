class Solution {
    public int maxTaskAssign(int[] tasks, int[] workers, int pills, int strength) {
        int[] t = tasks.clone();
        int[] w = workers.clone();
        Arrays.sort(t);
        Arrays.sort(w);
        int lo = 0;
        int hi = Math.min(t.length, w.length);
        while (lo < hi) { // the largest k that can be done
            int mid = (lo + hi + 1) / 2;
            if (canDo(t, w, pills, strength, mid)) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return lo;
    }

    /** Can the k easiest tasks be done by the k strongest workers? */
    private boolean canDo(int[] t, int[] w, int pills, int strength, int k) {
        int[] open = new int[k]; // tasks this worker could do with a pill, as a deque (easiest at the front)
        int head = 0;
        int tail = 0;
        int next = 0; // the next task not yet added to the deque
        for (int i = w.length - k; i < w.length; i++) { // the chosen workers, weakest first
            while (next < k && t[next] <= w[i] + strength) {
                open[tail++] = t[next++];
            }
            if (head == tail) {
                return false; // even with a pill this worker can do nothing left
            }
            if (open[head] <= w[i]) {
                head++; // the easiest open task, without a pill
            } else {
                if (pills == 0) {
                    return false;
                }
                pills--;
                tail--; // with a pill, take the hardest task reachable: save easy ones for weaker use later
            }
        }
        return true;
    }
}
