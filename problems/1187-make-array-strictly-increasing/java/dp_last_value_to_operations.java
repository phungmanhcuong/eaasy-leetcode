class Solution {
    public int makeArrayIncreasing(int[] arr1, int[] arr2) {
        int[] candidates = Arrays.stream(arr2).distinct().sorted().toArray();
        Map<Integer, Integer> best = new HashMap<>(); // last value of the prefix -> fewest operations
        best.put(-1, 0); // nothing placed yet: any first value is allowed
        for (int x : arr1) {
            Map<Integer, Integer> next = new HashMap<>();
            for (Map.Entry<Integer, Integer> e : best.entrySet()) {
                int last = e.getKey();
                int ops = e.getValue();
                if (x > last) {
                    next.merge(x, ops, Math::min); // keep x
                }
                int idx = upperBound(candidates, last);
                if (idx < candidates.length) {
                    next.merge(candidates[idx], ops + 1, Math::min); // replace by the smallest value above `last`
                }
            }
            if (next.isEmpty()) {
                return -1;
            }
            best = next;
        }
        return Collections.min(best.values());
    }

    /** First index whose value is greater than target. */
    private int upperBound(int[] a, int target) {
        int lo = 0;
        int hi = a.length;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (a[mid] > target) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }
}
