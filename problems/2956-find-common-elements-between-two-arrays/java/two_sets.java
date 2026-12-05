class Solution {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
        Set<Integer> in1 = new HashSet<>();
        Set<Integer> in2 = new HashSet<>();
        for (int x : nums1) {
            in1.add(x);
        }
        for (int x : nums2) {
            in2.add(x);
        }
        int a = 0;
        for (int x : nums1) {
            if (in2.contains(x)) {
                a++;
            }
        }
        int b = 0;
        for (int x : nums2) {
            if (in1.contains(x)) {
                b++;
            }
        }
        return new int[] {a, b};
    }
}
