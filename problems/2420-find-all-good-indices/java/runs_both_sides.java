class Solution {
    public List<Integer> goodIndices(int[] nums, int k) {
        int n = nums.length;
        int[] down = new int[n]; // length of the non-increasing run ending at i
        int[] up = new int[n]; // length of the non-decreasing run starting at i
        for (int i = 0; i < n; i++) {
            down[i] = i > 0 && nums[i] <= nums[i - 1] ? down[i - 1] + 1 : 1;
        }
        for (int i = n - 1; i >= 0; i--) {
            up[i] = i < n - 1 && nums[i] <= nums[i + 1] ? up[i + 1] + 1 : 1;
        }
        List<Integer> res = new ArrayList<>();
        for (int i = k; i < n - k; i++) {
            if (down[i - 1] >= k && up[i + 1] >= k) { // k numbers before and k after, not counting i
                res.add(i);
            }
        }
        return res;
    }
}
