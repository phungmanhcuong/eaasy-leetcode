class Solution {
    public int[] decompressRLElist(int[] nums) {
        List<Integer> out = new ArrayList<>();
        for (int i = 0; i < nums.length; i += 2) {
            for (int k = 0; k < nums[i]; k++) { // nums[i] copies of nums[i + 1]
                out.add(nums[i + 1]);
            }
        }
        int[] res = new int[out.size()];
        for (int i = 0; i < res.length; i++) {
            res[i] = out.get(i);
        }
        return res;
    }
}
