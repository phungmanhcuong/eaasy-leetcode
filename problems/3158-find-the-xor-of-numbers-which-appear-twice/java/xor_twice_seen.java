class Solution {
    public int duplicateNumbersXOR(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        int result = 0;
        for (int x : nums) {
            if (!seen.add(x)) {
                result ^= x; // second time we see x
            }
        }
        return result;
    }
}
