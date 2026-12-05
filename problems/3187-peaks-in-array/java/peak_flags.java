class Solution {
    private int[] tree;
    private int[] nums;
    private boolean[] peak;

    public List<Integer> countOfPeaks(int[] nums, int[][] queries) {
        int n = nums.length;
        this.nums = nums.clone();
        tree = new int[n + 1];
        peak = new boolean[n];
        for (int i = 1; i + 1 < n; i++) {
            refresh(i);
        }
        List<Integer> res = new ArrayList<>();
        for (int[] q : queries) {
            if (q[0] == 1) {
                int l = q[1];
                int r = q[2];
                // the ends of the range can never count as peaks
                res.add(r - l < 2 ? 0 : sum(r - 1) - sum(l));
            } else {
                this.nums[q[1]] = q[2];
                for (int i = q[1] - 1; i <= q[1] + 1; i++) { // only these three can change
                    if (i >= 1 && i + 1 < n) {
                        refresh(i);
                    }
                }
            }
        }
        return res;
    }

    private void refresh(int i) {
        boolean now = nums[i] > nums[i - 1] && nums[i] > nums[i + 1];
        if (now != peak[i]) {
            peak[i] = now;
            for (int j = i + 1; j < tree.length; j += j & -j) {
                tree[j] += now ? 1 : -1;
            }
        }
    }

    /** Number of peaks at positions 0..i. */
    private int sum(int i) {
        int s = 0;
        for (int j = i + 1; j > 0; j -= j & -j) {
            s += tree[j];
        }
        return s;
    }
}
