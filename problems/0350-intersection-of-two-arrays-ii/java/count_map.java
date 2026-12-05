class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return intersect(nums2, nums1); // count the smaller array
        }
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : nums1) {
            count.merge(x, 1, Integer::sum);
        }
        int[] res = new int[nums1.length];
        int size = 0;
        for (int x : nums2) {
            int left = count.getOrDefault(x, 0);
            if (left > 0) {
                res[size++] = x; // pair this copy with one unused copy from the first array
                count.put(x, left - 1);
            }
        }
        return Arrays.copyOf(res, size);
    }
}
