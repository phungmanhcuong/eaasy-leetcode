class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> first = new HashSet<>();
        for (int x : nums1) {
            first.add(x);
        }
        Set<Integer> common = new HashSet<>();
        for (int x : nums2) {
            if (first.contains(x)) {
                common.add(x); // a set: each common value once
            }
        }
        int[] res = new int[common.size()];
        int i = 0;
        for (int x : common) {
            res[i++] = x;
        }
        return res;
    }
}
