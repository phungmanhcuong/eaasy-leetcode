class Solution {
    private int[] jobs;
    private int[] load;
    private int best = Integer.MAX_VALUE;

    public int minimumTimeRequired(int[] jobs, int k) {
        this.jobs = jobs.clone();
        Arrays.sort(this.jobs);
        for (int i = 0, j = this.jobs.length - 1; i < j; i++, j--) { // largest jobs first: prune sooner
            int t = this.jobs[i];
            this.jobs[i] = this.jobs[j];
            this.jobs[j] = t;
        }
        load = new int[k];
        assign(0, 0);
        return best;
    }

    private void assign(int i, int currentMax) {
        if (currentMax >= best) {
            return; // cannot beat the best answer found
        }
        if (i == jobs.length) {
            best = currentMax;
            return;
        }
        Set<Integer> tried = new HashSet<>(); // workers with the same load give the same result
        for (int w = 0; w < load.length; w++) {
            if (!tried.add(load[w])) {
                continue;
            }
            load[w] += jobs[i];
            assign(i + 1, Math.max(currentMax, load[w]));
            load[w] -= jobs[i];
            if (load[w] == 0) {
                break; // all empty workers are alike: trying one is enough
            }
        }
    }
}
