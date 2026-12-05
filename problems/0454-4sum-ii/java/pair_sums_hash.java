class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        Map<Integer, Integer> count = new HashMap<>(); // sum a + b -> number of pairs with that sum
        for (int a : nums1) {
            for (int b : nums2) {
                count.merge(a + b, 1, Integer::sum);
            }
        }
        int total = 0;
        for (int c : nums3) {
            for (int d : nums4) {
                total += count.getOrDefault(-(c + d), 0); // every pair (a, b) with a + b == -(c + d)
            }
        }
        return total;
    }
}
