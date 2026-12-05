class Solution {
    public int minimumDifference(int[] nums) {
        int n = nums.length / 2;
        long total = 0;
        for (int x : nums) {
            total += x;
        }
        List<List<Long>> left = sums(nums, 0, n); // left.get(k): sums of k elements from the first half
        List<List<Long>> right = sums(nums, n, 2 * n);
        for (List<Long> list : right) {
            Collections.sort(list);
        }
        long best = Long.MAX_VALUE;
        for (int k = 0; k <= n; k++) {
            List<Long> r = right.get(n - k); // the other n - k elements of the first group
            for (long a : left.get(k)) {
                // group sum s = a + b; the difference is |total - 2s|; the best b is near total / 2 - a
                double want = total / 2.0 - a;
                int lo = 0;
                int hi = r.size();
                while (lo < hi) {
                    int mid = (lo + hi) / 2;
                    if (r.get(mid) < want) {
                        lo = mid + 1;
                    } else {
                        hi = mid;
                    }
                }
                for (int idx = lo - 1; idx <= lo; idx++) {
                    if (idx >= 0 && idx < r.size()) {
                        best = Math.min(best, Math.abs(total - 2 * (a + r.get(idx))));
                    }
                }
            }
        }
        return (int) best;
    }

    private List<List<Long>> sums(int[] nums, int from, int to) {
        int size = to - from;
        List<List<Long>> res = new ArrayList<>();
        for (int k = 0; k <= size; k++) {
            res.add(new ArrayList<>());
        }
        for (int mask = 0; mask < (1 << size); mask++) {
            long s = 0;
            for (int i = 0; i < size; i++) {
                if ((mask >> i & 1) == 1) {
                    s += nums[from + i];
                }
            }
            res.get(Integer.bitCount(mask)).add(s);
        }
        return res;
    }
}
