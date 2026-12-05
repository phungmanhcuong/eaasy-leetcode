class Solution {
    public int missingMultiple(int[] nums, int k) {
        Set<Integer> present = new HashSet<>();
        for (int x : nums) {
            present.add(x);
        }
        int m = k;
        while (present.contains(m)) {
            m += k; // the next multiple
        }
        return m;
    }
}
