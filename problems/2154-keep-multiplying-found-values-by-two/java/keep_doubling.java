class Solution {
    public int findFinalValue(int[] nums, int original) {
        Set<Integer> seen = new HashSet<>();
        for (int x : nums) {
            seen.add(x);
        }
        while (seen.contains(original)) {
            original *= 2;
        }
        return original;
    }
}
