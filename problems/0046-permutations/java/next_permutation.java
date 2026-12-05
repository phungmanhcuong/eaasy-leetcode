class Solution {
    public List<List<Integer>> permute(int[] nums) {
        Arrays.sort(nums); // the first arrangement in dictionary order
        List<List<Integer>> res = new ArrayList<>();
        do {
            List<Integer> copy = new ArrayList<>();
            for (int x : nums) {
                copy.add(x);
            }
            res.add(copy);
        } while (next(nums));
        return res;
    }

    /** Steps to the next arrangement (problem 31); false when nums was the last one. */
    private boolean next(int[] nums) {
        int i = nums.length - 2;
        while (i >= 0 && nums[i] >= nums[i + 1]) {
            i--;
        }
        if (i < 0) {
            return false;
        }
        int j = nums.length - 1;
        while (nums[j] <= nums[i]) {
            j--;
        }
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
        for (int lo = i + 1, hi = nums.length - 1; lo < hi; lo++, hi--) {
            tmp = nums[lo];
            nums[lo] = nums[hi];
            nums[hi] = tmp;
        }
        return true;
    }
}
