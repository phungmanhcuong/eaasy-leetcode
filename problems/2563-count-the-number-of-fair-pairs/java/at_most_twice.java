class Solution {
    public long countFairPairs(int[] nums, int lower, int upper) {
        int[] a = nums.clone();
        Arrays.sort(a);
        return atMost(a, upper) - atMost(a, (long) lower - 1);
    }

    /** Pairs i < j with a[i] + a[j] <= limit. */
    private long atMost(int[] a, long limit) {
        long count = 0;
        int i = 0;
        int j = a.length - 1;
        while (i < j) {
            if ((long) a[i] + a[j] <= limit) {
                count += j - i; // a[i] works with every partner from i + 1 to j
                i++;
            } else {
                j--;
            }
        }
        return count;
    }
}
