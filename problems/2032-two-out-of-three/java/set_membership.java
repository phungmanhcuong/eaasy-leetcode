class Solution {
    public List<Integer> twoOutOfThree(int[] nums1, int[] nums2, int[] nums3) {
        int[] arrays = new int[101]; // in how many of the arrays each value appears
        for (int[] nums : new int[][] {nums1, nums2, nums3}) {
            boolean[] seen = new boolean[101];
            for (int x : nums) {
                if (!seen[x]) {
                    seen[x] = true; // count each array once per value
                    arrays[x]++;
                }
            }
        }
        List<Integer> res = new ArrayList<>();
        for (int v = 1; v <= 100; v++) {
            if (arrays[v] >= 2) {
                res.add(v);
            }
        }
        return res;
    }
}
