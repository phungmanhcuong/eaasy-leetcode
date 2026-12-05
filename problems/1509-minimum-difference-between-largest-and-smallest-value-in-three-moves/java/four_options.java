class Solution {
    public int minDifference(int[] nums) {
        int n = nums.length;
        if (n <= 4) {
            return 0; // change up to 3 numbers to equal the remaining one
        }
        int[] a = nums.clone();
        Arrays.sort(a);
        int best = Integer.MAX_VALUE;
        for (int low = 0; low <= 3; low++) { // remove `low` from the bottom and 3 - low from the top
            best = Math.min(best, a[n - 1 - (3 - low)] - a[low]);
        }
        return best;
    }
}
