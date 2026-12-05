class Solution {
    public int findShortestSubArray(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();
        Map<Integer, Integer> first = new HashMap<>();
        Map<Integer, Integer> last = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            count.merge(nums[i], 1, Integer::sum);
            first.putIfAbsent(nums[i], i);
            last.put(nums[i], i);
        }
        int degree = Collections.max(count.values());
        int best = nums.length;
        for (int x : count.keySet()) {
            if (count.get(x) == degree) {
                best = Math.min(best, last.get(x) - first.get(x) + 1); // the span holding every copy of x
            }
        }
        return best;
    }
}
