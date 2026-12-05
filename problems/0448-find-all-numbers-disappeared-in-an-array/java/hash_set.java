class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        Set<Integer> present = new HashSet<>();
        for (int x : nums) {
            present.add(x);
        }
        List<Integer> res = new ArrayList<>();
        for (int v = 1; v <= nums.length; v++) {
            if (!present.contains(v)) {
                res.add(v);
            }
        }
        return res;
    }
}
