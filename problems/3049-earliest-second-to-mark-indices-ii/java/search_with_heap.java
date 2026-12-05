class Solution {
    public int earliestSecondToMarkIndices(int[] nums, int[] changeIndices) {
        int n = nums.length;
        int m = changeIndices.length;
        int[] first = new int[n]; // first second (0-based) each index appears, -1 = never
        Arrays.fill(first, -1);
        for (int s = 0; s < m; s++) {
            if (first[changeIndices[s] - 1] == -1) {
                first[changeIndices[s] - 1] = s;
            }
        }
        long total = n; // one mark per index
        for (int v : nums) {
            total += v; // plus every count-down step, if we never use "set to 0"
        }
        int lo = 1;
        int hi = m + 1; // m + 1 means "never"
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (canFinish(nums, changeIndices, first, total, mid)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo > m ? -1 : lo;
    }

    private boolean canFinish(int[] nums, int[] change, int[] first, long total, int t) {
        PriorityQueue<Integer> chosen = new PriorityQueue<>(); // values of indices we "set to 0"
        long saved = 0; // count-down steps those moves save
        int spare = 0; // spare seconds after the current one (for marks and count-downs)
        for (int s = t - 1; s >= 0; s--) {
            int i = change[s] - 1;
            if (nums[i] == 0 || first[i] != s) {
                spare++; // not a useful "set to 0" second
                continue;
            }
            chosen.add(nums[i]); // use this second to set index i to 0
            saved += nums[i];
            if (chosen.size() > spare) { // not enough later seconds to mark all of them
                saved -= chosen.poll(); // give up the one that saves the least
                spare++; // its second becomes spare again
            }
        }
        // spare seconds must cover: marks for chosen indices, plus everything else (count-downs and marks)
        long needed = total - saved;
        return spare >= needed;
    }
}
