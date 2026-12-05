class Solution {
    public List<Integer> countSmaller(int[] nums) {
        List<Integer> sorted = new ArrayList<>(); // the values to the right of the current index, sorted
        Integer[] res = new Integer[nums.length];
        for (int i = nums.length - 1; i >= 0; i--) {
            int lo = 0;
            int hi = sorted.size(); // first position whose value is >= nums[i]
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (sorted.get(mid) < nums[i]) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            res[i] = lo; // exactly lo values are strictly smaller
            sorted.add(lo, nums[i]); // O(n) shift
        }
        return Arrays.asList(res);
    }
}
