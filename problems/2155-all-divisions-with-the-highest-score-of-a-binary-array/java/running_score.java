class Solution {
    public List<Integer> maxScoreIndices(int[] nums) {
        int score = 0;
        for (int x : nums) {
            score += x; // split at 0: everything is on the right, so the score counts the 1s
        }
        int best = score;
        List<Integer> res = new ArrayList<>(List.of(0));
        for (int i = 0; i < nums.length; i++) {
            score += nums[i] == 0 ? 1 : -1; // nums[i] moves from the right part to the left part
            if (score > best) {
                best = score;
                res = new ArrayList<>();
            }
            if (score == best) {
                res.add(i + 1);
            }
        }
        return res;
    }
}
