class Solution {
    public int repeatedNTimes(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int x : nums) {
            if (!seen.add(x)) {
                return x; // every other value occurs exactly once
            }
        }
        return -1; // not reached
    }
}
