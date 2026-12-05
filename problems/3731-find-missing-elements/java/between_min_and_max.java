class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        Set<Integer> present = new HashSet<>();
        int lo = Integer.MAX_VALUE;
        int hi = Integer.MIN_VALUE;
        for (int x : nums) {
            present.add(x);
            lo = Math.min(lo, x);
            hi = Math.max(hi, x);
        }
        List<Integer> res = new ArrayList<>();
        for (int v = lo + 1; v < hi; v++) {
            if (!present.contains(v)) {
                res.add(v);
            }
        }
        return res;
    }
}
