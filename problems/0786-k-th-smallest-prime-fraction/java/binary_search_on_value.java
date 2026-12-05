class Solution {
    public int[] kthSmallestPrimeFraction(int[] arr, int k) {
        int n = arr.length;
        double lo = 0;
        double hi = 1;
        while (true) {
            double mid = (lo + hi) / 2;
            int count = 0; // fractions arr[i] / arr[j] that are <= mid
            int p = 0; // the largest such fraction is p / q
            int q = 1;
            int i = -1;
            for (int j = 1; j < n; j++) {
                // as the denominator grows, more numerators qualify: i only moves right
                while (i + 1 < j && arr[i + 1] <= mid * arr[j]) {
                    i++;
                }
                count += i + 1;
                if (i >= 0 && (long) arr[i] * q > (long) p * arr[j]) { // compare exactly, without division
                    p = arr[i];
                    q = arr[j];
                }
            }
            if (count == k) {
                return new int[] {p, q}; // exactly k fractions are <= mid: the largest of them is the k-th
            }
            if (count < k) {
                lo = mid;
            } else {
                hi = mid;
            }
        }
    }
}
