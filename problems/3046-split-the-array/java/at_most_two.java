class Solution {
    public boolean isPossibleToSplit(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : nums) {
            if (count.merge(x, 1, Integer::sum) > 2) {
                return false; // a third copy has no half to go to
            }
        }
        return true;
    }
}
