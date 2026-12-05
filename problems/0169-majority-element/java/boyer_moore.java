class Solution {
    public int majorityElement(int[] nums) {
        int candidate = 0;
        int count = 0; // how many uncancelled copies of the candidate are in hand
        for (int x : nums) {
            if (count == 0) {
                candidate = x; // everything before has cancelled out: start again
            }
            count += x == candidate ? 1 : -1; // a different value cancels one copy
        }
        return candidate;
    }
}
