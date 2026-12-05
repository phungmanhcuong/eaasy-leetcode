class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
        int smaller = 0;
        int equal = 0;
        for (int x : nums) {
            if (x < target) {
                smaller++;
            } else if (x == target) {
                equal++;
            }
        }
        List<Integer> res = new ArrayList<>();
        for (int i = smaller; i < smaller + equal; i++) {
            res.add(i); // the target's places right after the smaller numbers
        }
        return res;
    }
}
