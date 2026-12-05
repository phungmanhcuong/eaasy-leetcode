class Solution {
    public int countDistinctIntegers(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int x : nums) {
            seen.add(x);
            int r = 0;
            for (int v = x; v > 0; v /= 10) {
                r = r * 10 + v % 10; // reversing drops leading zeros on its own
            }
            seen.add(r);
        }
        return seen.size();
    }
}
