class Solution {
    public int maximumSetSize(int[] nums1, int[] nums2) {
        Set<Integer> s1 = new HashSet<>();
        Set<Integer> s2 = new HashSet<>();
        for (int x : nums1) {
            s1.add(x);
        }
        for (int x : nums2) {
            s2.add(x);
        }
        int shared = 0;
        for (int x : s1) {
            if (s2.contains(x)) {
                shared++;
            }
        }
        int half = nums1.length / 2;
        int only1 = Math.min(s1.size() - shared, half); // values only nums1 has
        int only2 = Math.min(s2.size() - shared, half); // values only nums2 has
        return Math.min(only1 + only2 + shared, 2 * half); // shared values fill the free spots
    }
}
