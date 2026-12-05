class Solution {
    public int waysToMakeFair(int[] nums) {
        int evenRight = 0; // sums of elements after i, by their current index parity
        int oddRight = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i % 2 == 0) {
                evenRight += nums[i];
            } else {
                oddRight += nums[i];
            }
        }
        int evenLeft = 0;
        int oddLeft = 0;
        int ways = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i % 2 == 0) {
                evenRight -= nums[i]; // nums[i] is removed, not on either side
            } else {
                oddRight -= nums[i];
            }
            // after removal, the elements to the right shift by one: their parity swaps
            if (evenLeft + oddRight == oddLeft + evenRight) {
                ways++;
            }
            if (i % 2 == 0) {
                evenLeft += nums[i];
            } else {
                oddLeft += nums[i];
            }
        }
        return ways;
    }
}
