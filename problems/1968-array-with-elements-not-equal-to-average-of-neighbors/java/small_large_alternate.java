class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int n = a.length;
        int half = (n + 1) / 2; // the smaller half goes to even positions
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = i % 2 == 0 ? a[i / 2] : a[half + i / 2];
        }
        return res;
    }
}
