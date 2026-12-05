class Solution {
    public long[] unmarkedSumArray(int[] nums, int[][] queries) {
        int n = nums.length;
        Integer[] order = new Integer[n];
        long unmarked = 0;
        for (int i = 0; i < n; i++) {
            order[i] = i;
            unmarked += nums[i];
        }
        Arrays.sort(order, (a, b) -> nums[a] != nums[b] ? Integer.compare(nums[a], nums[b]) : Integer.compare(a, b));
        boolean[] marked = new boolean[n];
        int p = 0; // next candidate in sorted order
        long[] res = new long[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int idx = queries[q][0];
            if (!marked[idx]) {
                marked[idx] = true;
                unmarked -= nums[idx];
            }
            for (int k = queries[q][1]; k > 0 && p < n; p++) {
                int i = order[p];
                if (!marked[i]) { // the smallest unmarked number
                    marked[i] = true;
                    unmarked -= nums[i];
                    k--;
                }
            }
            res[q] = unmarked;
        }
        return res;
    }
}
