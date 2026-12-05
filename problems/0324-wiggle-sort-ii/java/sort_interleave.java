class Solution {
    public void wiggleSort(int[] nums) {
        int n = nums.length;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int small = (n - 1) / 2; // top of the smaller half: sorted[0..small]
        int large = n - 1; // top of the larger half
        for (int i = 0; i < n; i++) {
            // even positions take the smaller half from its top down, odd positions the larger half from its top down
            nums[i] = (i % 2 == 0) ? sorted[small--] : sorted[large--];
        }
    }
}
