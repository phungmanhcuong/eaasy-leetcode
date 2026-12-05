class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums); // sorting is used only to make equal values neighbours
        List<List<Integer>> res = new ArrayList<>();
        int n = nums.length;
        for (int i = 0; i < n - 2; i++) {
            if (nums[i] > 0) {
                break;
            }
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            Set<Integer> seen = new HashSet<>();
            for (int j = i + 1; j < n; j++) {
                int need = -nums[i] - nums[j];
                if (seen.contains(need)) {
                    res.add(Arrays.asList(nums[i], need, nums[j]));
                    while (j + 1 < n && nums[j + 1] == nums[j]) {
                        j++; // the same third value would repeat the triple
                    }
                }
                seen.add(nums[j]);
            }
        }
        return res;
    }
}
