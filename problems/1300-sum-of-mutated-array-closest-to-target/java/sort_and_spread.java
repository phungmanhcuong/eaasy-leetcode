class Solution {
    public int findBestValue(int[] arr, int target) {
        int[] a = arr.clone();
        Arrays.sort(a);
        int n = a.length;
        int remaining = target;
        for (int i = 0; i < n; i++) {
            int left = n - i; // values a[i..] would all be capped
            if ((long) a[i] * left >= remaining) {
                // an even share of the budget fits under a[i]: the best cap is the share rounded down or up
                int low = remaining / left;
                int diffLow = Math.abs(cappedSum(a, low) - target);
                int diffHigh = Math.abs(cappedSum(a, low + 1) - target);
                return diffLow <= diffHigh ? low : low + 1; // on a tie the smaller cap wins
            }
            remaining -= a[i]; // a[i] stays as it is
        }
        return a[n - 1]; // even without any cap the sum is below the target
    }

    private int cappedSum(int[] a, int cap) {
        int sum = 0;
        for (int x : a) {
            sum += Math.min(x, cap);
        }
        return sum;
    }
}
