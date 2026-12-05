class Solution {
    public int minOperations(int[] nums) {
        int adds = 0;
        int longest = 0; // the most bits any number has
        for (int x : nums) {
            adds += Integer.bitCount(x); // every 1 bit needs one "+1"
            longest = Math.max(longest, 32 - Integer.numberOfLeadingZeros(x));
        }
        return adds + Math.max(0, longest - 1); // doublings are shared by the whole array
    }
}
