class Solution {
    public int thirdMax(int[] nums) {
        Integer first = null; // largest distinct value so far (null: not found yet)
        Integer second = null;
        Integer third = null;
        for (Integer x : nums) {
            if (x.equals(first) || x.equals(second) || x.equals(third)) {
                continue; // a duplicate does not count
            }
            if (first == null || x > first) {
                third = second;
                second = first;
                first = x;
            } else if (second == null || x > second) {
                third = second;
                second = x;
            } else if (third == null || x > third) {
                third = x;
            }
        }
        return third != null ? third : first;
    }
}
