class Solution {
    public int smallestRangeII(int[] nums, int k) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int n = a.length;
        int best = a[n - 1] - a[0]; // everything moved in the same direction
        for (int i = 0; i + 1 < n; i++) {
            // a[0..i] go up by k, a[i+1..n-1] go down by k
            int high = Math.max(a[i] + k, a[n - 1] - k);
            int low = Math.min(a[0] + k, a[i + 1] - k);
            best = Math.min(best, high - low);
        }
        return best;
    }
}
