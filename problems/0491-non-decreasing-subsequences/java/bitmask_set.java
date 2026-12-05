class Solution {
    public List<List<Integer>> findSubsequences(int[] nums) {
        int n = nums.length;
        Set<List<Integer>> found = new HashSet<>();
        for (int mask = 1; mask < (1 << n); mask++) {
            if (Integer.bitCount(mask) < 2) {
                continue;
            }
            List<Integer> seq = new ArrayList<>();
            boolean ok = true;
            for (int i = 0; i < n && ok; i++) {
                if ((mask >> i & 1) == 1) {
                    ok = seq.isEmpty() || seq.get(seq.size() - 1) <= nums[i];
                    seq.add(nums[i]);
                }
            }
            if (ok) {
                found.add(seq); // the set removes equal sequences chosen from different indices
            }
        }
        return new ArrayList<>(found);
    }
}
