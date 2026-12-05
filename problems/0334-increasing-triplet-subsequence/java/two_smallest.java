class Solution {
    public boolean increasingTriplet(int[] nums) {
        int first = Integer.MAX_VALUE; // smallest value seen
        int second = Integer.MAX_VALUE; // smallest value that has a smaller value before it
        for (int x : nums) {
            if (x <= first) {
                first = x;
            } else if (x <= second) {
                second = x; // x > first: a pair (first, x) exists
            } else {
                return true; // x > second, and second has a smaller value before it
            }
        }
        return false;
    }
}
