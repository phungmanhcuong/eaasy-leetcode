class Solution {
    public int minImpossibleOR(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int x : nums) {
            seen.add(x);
        }
        int p = 1;
        while (seen.contains(p)) {
            p <<= 1; // a power of 2 can only come from itself
        }
        return p;
    }
}
