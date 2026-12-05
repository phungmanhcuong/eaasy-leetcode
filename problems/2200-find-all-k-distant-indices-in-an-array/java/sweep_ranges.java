class Solution {
    public List<Integer> findKDistantIndices(int[] nums, int key, int k) {
        List<Integer> res = new ArrayList<>();
        int next = 0; // the smallest index not added yet
        for (int j = 0; j < nums.length; j++) {
            if (nums[j] != key) {
                continue;
            }
            for (int i = Math.max(next, j - k); i <= Math.min(nums.length - 1, j + k); i++) {
                res.add(i); // within k of this key
            }
            next = Math.max(next, j + k + 1);
        }
        return res;
    }
}
