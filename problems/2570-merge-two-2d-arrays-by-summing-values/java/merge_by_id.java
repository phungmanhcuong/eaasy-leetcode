class Solution {
    public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        List<int[]> out = new ArrayList<>();
        int i = 0;
        int j = 0;
        while (i < nums1.length || j < nums2.length) {
            if (j == nums2.length || (i < nums1.length && nums1[i][0] < nums2[j][0])) {
                out.add(nums1[i++].clone());
            } else if (i == nums1.length || nums2[j][0] < nums1[i][0]) {
                out.add(nums2[j++].clone());
            } else {
                out.add(new int[] {nums1[i][0], nums1[i++][1] + nums2[j++][1]}); // the same id in both
            }
        }
        return out.toArray(new int[0][]);
    }
}
