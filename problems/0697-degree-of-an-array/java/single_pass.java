class Solution {
    public int findShortestSubArray(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();
        Map<Integer, Integer> first = new HashMap<>();
        int degree = 0;
        int best = 0;
        for (int i = 0; i < nums.length; i++) {
            first.putIfAbsent(nums[i], i);
            int c = count.merge(nums[i], 1, Integer::sum);
            int span = i - first.get(nums[i]) + 1; // from the first copy to this one
            if (c > degree) {
                degree = c; // a new highest frequency: its span replaces the answer
                best = span;
            } else if (c == degree) {
                best = Math.min(best, span);
            }
        }
        return best;
    }
}
