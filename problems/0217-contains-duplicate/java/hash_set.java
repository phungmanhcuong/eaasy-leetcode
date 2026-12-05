class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int x : nums) {
            if (!seen.add(x)) { // add returns false when x was already in the set
                return true;
            }
        }
        return false;
    }
}
