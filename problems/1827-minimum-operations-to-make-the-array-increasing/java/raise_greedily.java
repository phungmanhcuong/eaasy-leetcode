class Solution {
    public int minOperations(int[] nums) {
        int ops = 0;
        int prev = 0; // the value the previous number ended with
        for (int x : nums) {
            int need = Math.max(x, prev + 1); // as small as allowed: leaves the most room later
            ops += need - x;
            prev = need;
        }
        return ops;
    }
}
