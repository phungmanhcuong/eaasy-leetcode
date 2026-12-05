class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        Map<Integer, Integer> last = new HashMap<>();
        for (int d : nums4) {
            last.merge(d, 1, Integer::sum);
        }
        int total = 0;
        for (int a : nums1) {
            for (int b : nums2) {
                for (int c : nums3) {
                    total += last.getOrDefault(-(a + b + c), 0);
                }
            }
        }
        return total;
    }
}
