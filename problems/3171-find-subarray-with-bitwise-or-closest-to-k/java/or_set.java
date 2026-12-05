class Solution {
    public int minimumDifference(int[] nums, int k) {
        Set<Integer> ending = new HashSet<>(); // ORs of all subarrays ending at the current position
        int best = Integer.MAX_VALUE;
        for (int x : nums) {
            Set<Integer> next = new HashSet<>();
            next.add(x);
            for (int v : ending) {
                next.add(v | x); // extend each subarray by x
            }
            for (int v : next) {
                best = Math.min(best, Math.abs(k - v));
            }
            ending = next;
        }
        return best;
    }
}
