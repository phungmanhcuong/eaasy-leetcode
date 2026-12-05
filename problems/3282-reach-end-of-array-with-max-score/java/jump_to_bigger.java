class Solution {
    public long findMaximumScore(List<Integer> nums) {
        long total = 0;
        long best = 0; // the biggest number seen so far: the one we are "riding"
        for (int i = 0; i + 1 < nums.size(); i++) {
            best = Math.max(best, nums.get(i));
            total += best; // each index passed scores the current biggest number
        }
        return total;
    }
}
