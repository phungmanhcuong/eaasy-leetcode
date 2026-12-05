class Solution {
    public int[] sortEvenOdd(int[] nums) {
        int n = nums.length;
        int[] even = new int[(n + 1) / 2];
        int[] odd = new int[n / 2];
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                even[i / 2] = nums[i];
            } else {
                odd[i / 2] = nums[i];
            }
        }
        Arrays.sort(even); // even places: smallest first
        Arrays.sort(odd); // odd places: largest first (read backwards below)
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = i % 2 == 0 ? even[i / 2] : odd[odd.length - 1 - i / 2];
        }
        return res;
    }
}
