class Solution {
    public int minimumOperations(int[] nums) {
        Set<Integer> values = new HashSet<>();
        for (int x : nums) {
            if (x > 0) {
                values.add(x); // each distinct positive value needs one operation
            }
        }
        return values.size();
    }
}
