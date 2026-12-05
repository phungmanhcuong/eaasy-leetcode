class Solution {
    public int[] smallestTrimmedNumbers(String[] nums, int[][] queries) {
        int n = nums.length;
        int len = nums[0].length();
        int[] res = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int trim = queries[q][1];
            Integer[] idx = new Integer[n];
            for (int i = 0; i < n; i++) {
                idx[i] = i;
            }
            // same length, so comparing the text compares the numbers; ties go to the smaller index
            Arrays.sort(idx, (a, b) -> {
                int c = nums[a].substring(len - trim).compareTo(nums[b].substring(len - trim));
                return c != 0 ? c : a - b;
            });
            res[q] = idx[queries[q][0] - 1];
        }
        return res;
    }
}
