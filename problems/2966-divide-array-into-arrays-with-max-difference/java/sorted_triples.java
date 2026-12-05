class Solution {
    public int[][] divideArray(int[] nums, int k) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int[][] res = new int[a.length / 3][];
        for (int i = 0; i < a.length; i += 3) {
            if (a[i + 2] - a[i] > k) {
                return new int[0][]; // the tightest possible group is still too wide
            }
            res[i / 3] = new int[] {a[i], a[i + 1], a[i + 2]};
        }
        return res;
    }
}
