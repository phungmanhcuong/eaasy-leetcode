class Solution {
    public int minimumOperations(List<Integer> nums) {
        int[] best = new int[4]; // best[v]: longest non-decreasing subsequence ending with value v
        for (int x : nums) {
            int longest = 0;
            for (int v = 1; v <= x; v++) {
                longest = Math.max(longest, best[v]); // anything ending with a value up to x
            }
            best[x] = longest + 1;
        }
        return nums.size() - Math.max(best[1], Math.max(best[2], best[3])); // remove everything else
    }
}
