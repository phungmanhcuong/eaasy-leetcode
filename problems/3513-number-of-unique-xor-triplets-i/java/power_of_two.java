class Solution {
    public int uniqueXorTriplets(int[] nums) {
        int n = nums.length; // nums holds exactly 1 .. n
        if (n <= 2) {
            return n;
        }
        return 1 << (32 - Integer.numberOfLeadingZeros(n)); // every value below the next power of two
    }
}
