class Solution {
    public int[] answerQueries(int[] nums, int[] queries) {
        int[] a = nums.clone();
        Arrays.sort(a);
        for (int i = 1; i < a.length; i++) {
            a[i] += a[i - 1]; // a[i]: the sum of the i + 1 smallest numbers
        }
        int[] res = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int lo = 0;
            int hi = a.length;
            while (lo < hi) { // how many prefix sums fit under the limit
                int mid = (lo + hi) / 2;
                if (a[mid] <= queries[q]) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            res[q] = lo;
        }
        return res;
    }
}
