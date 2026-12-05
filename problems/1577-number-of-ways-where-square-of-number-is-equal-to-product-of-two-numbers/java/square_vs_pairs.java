class Solution {
    public int numTriplets(int[] nums1, int[] nums2) {
        return count(nums1, nums2) + count(nums2, nums1);
    }

    /** Triplets with the square from `a` and the pair from `b`. */
    private int count(int[] a, int[] b) {
        int total = 0;
        for (int x : a) {
            long square = (long) x * x;
            Map<Integer, Integer> seen = new HashMap<>(); // values of b met so far
            for (int y : b) {
                if (square % y == 0 && square / y <= Integer.MAX_VALUE) {
                    total += seen.getOrDefault((int) (square / y), 0); // earlier partners z with y * z = x * x
                }
                seen.merge(y, 1, Integer::sum);
            }
        }
        return total;
    }
}
