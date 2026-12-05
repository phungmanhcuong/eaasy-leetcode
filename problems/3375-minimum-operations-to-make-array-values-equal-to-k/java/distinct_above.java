class Solution {
    public int minOperations(int[] nums, int k) {
        Set<Integer> above = new HashSet<>();
        for (int x : nums) {
            if (x < k) {
                return -1; // values can only go down
            }
            if (x > k) {
                above.add(x);
            }
        }
        return above.size(); // one operation per different value above k
    }
}
