class Solution {
    public boolean uniformArray(int[] nums1) {
        long minOdd = Long.MAX_VALUE;
        long minEven = Long.MAX_VALUE;
        for (int x : nums1) {
            if (x % 2 == 1) {
                minOdd = Math.min(minOdd, x);
            } else {
                minEven = Math.min(minEven, x);
            }
        }
        if (minOdd == Long.MAX_VALUE || minEven == Long.MAX_VALUE) {
            return true; // already one parity
        }
        return minOdd < minEven; // every even number has a smaller odd number to subtract
    }
}
