class Solution {
    public int maxProfitAssignment(int[] difficulty, int[] profit, int[] worker) {
        int n = difficulty.length;
        Integer[] jobs = new Integer[n];
        for (int i = 0; i < n; i++) {
            jobs[i] = i;
        }
        Arrays.sort(jobs, (a, b) -> difficulty[a] - difficulty[b]); // easiest job first
        int[] workers = worker.clone();
        Arrays.sort(workers); // weakest worker first
        int total = 0;
        int best = 0; // best profit among the jobs the current worker can do
        int j = 0;
        for (int ability : workers) {
            while (j < n && difficulty[jobs[j]] <= ability) {
                best = Math.max(best, profit[jobs[j]]); // stays valid for every stronger worker
                j++;
            }
            total += best;
        }
        return total;
    }
}
