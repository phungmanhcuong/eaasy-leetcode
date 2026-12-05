class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int[] smaller = new int[102]; // first counts, then smaller[v]: how many values are below v
        for (int x : nums) {
            smaller[x + 1]++;
        }
        for (int v = 1; v < smaller.length; v++) {
            smaller[v] += smaller[v - 1];
        }
        int[] res = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            res[i] = smaller[nums[i]];
        }
        return res;
    }
}
