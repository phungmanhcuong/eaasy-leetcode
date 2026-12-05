class Solution {
    public List<Long> minOperations(int[] nums, int[] queries) {
        int n = nums.length;
        int[] a = nums.clone();
        Arrays.sort(a);
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + a[i];
        }
        List<Long> res = new ArrayList<>();
        for (int q : queries) {
            int lo = 0;
            int hi = n;
            while (lo < hi) { // how many numbers are below q
                int mid = (lo + hi) / 2;
                if (a[mid] < q) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            long below = (long) q * lo - prefix[lo]; // raise these up to q
            long above = (prefix[n] - prefix[lo]) - (long) q * (n - lo); // lower these down to q
            res.add(below + above);
        }
        return res;
    }
}
