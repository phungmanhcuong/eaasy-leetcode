class Solution {
    public int longestBalanced(int[] nums) {
        int n = nums.length;
        int best = 0;
        for (int i = 0; i < n; i++) {
            Set<Integer> evens = new HashSet<>();
            Set<Integer> odds = new HashSet<>();
            for (int j = i; j < n; j++) {
                (nums[j] % 2 == 0 ? evens : odds).add(nums[j]);
                if (evens.size() == odds.size()) { // as many different evens as odds
                    best = Math.max(best, j - i + 1);
                }
            }
        }
        return best;
    }
}
