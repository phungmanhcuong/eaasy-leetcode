class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        int[] a = nums.clone();
        Arrays.sort(a);
        for (int i = 0; i < a.length && k > 0 && a[i] < 0; i++) {
            a[i] = -a[i]; // the most negative values gain the most
            k--;
        }
        int sum = 0;
        int smallest = Integer.MAX_VALUE; // all values are non-negative now, or the flips ran out
        for (int x : a) {
            sum += x;
            smallest = Math.min(smallest, Math.abs(x));
        }
        // pairs of leftover flips cancel on one element; a single one costs twice the smallest value
        return k % 2 == 1 ? sum - 2 * smallest : sum;
    }
}
