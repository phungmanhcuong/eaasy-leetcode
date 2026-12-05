class Solution {
    public int minLengthAfterRemovals(List<Integer> nums) {
        Map<Integer, Integer> count = new HashMap<>();
        int most = 0; // size of the biggest group of equal numbers
        for (int x : nums) {
            most = Math.max(most, count.merge(x, 1, Integer::sum));
        }
        int n = nums.size();
        if (2 * most > n) {
            return 2 * most - n; // the extra copies of the big group have no partner
        }
        return n % 2; // everything pairs up, except one number if n is odd
    }
}
