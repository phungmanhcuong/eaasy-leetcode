class Solution {
    public int minimumOperations(int[] nums) {
        int n = nums.length;
        int[] even = topTwo(nums, 0); // {best value, its count, second count}
        int[] odd = topTwo(nums, 1);
        int keep;
        if (even[0] != odd[0]) {
            keep = even[1] + odd[1]; // both keep their most common value
        } else {
            keep = Math.max(even[1] + odd[2], even[2] + odd[1]); // one group must use its second choice
        }
        return n - keep;
    }

    private int[] topTwo(int[] nums, int start) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int i = start; i < nums.length; i += 2) {
            count.merge(nums[i], 1, Integer::sum);
        }
        int bestValue = 0;
        int best = 0;
        int second = 0;
        for (Map.Entry<Integer, Integer> e : count.entrySet()) {
            if (e.getValue() > best) {
                second = best;
                best = e.getValue();
                bestValue = e.getKey();
            } else if (e.getValue() > second) {
                second = e.getValue();
            }
        }
        return new int[] {bestValue, best, second}; // value 0 never appears, so it works as "none"
    }
}
