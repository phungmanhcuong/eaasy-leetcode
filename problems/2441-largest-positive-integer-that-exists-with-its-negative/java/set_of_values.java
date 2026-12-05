class Solution {
    public int findMaxK(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int x : nums) {
            seen.add(x);
        }
        int best = -1;
        for (int x : nums) {
            if (x > best && seen.contains(-x)) {
                best = x; // x > best >= -1 means x is positive here
            }
        }
        return best;
    }
}
