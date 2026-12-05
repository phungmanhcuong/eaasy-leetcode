class Solution {
    public int maxDistinctElements(int[] nums, int k) {
        int[] a = nums.clone();
        Arrays.sort(a);
        long last = Long.MIN_VALUE; // the last value given out
        int count = 0;
        for (int x : a) {
            long v = Math.max(last + 1, (long) x - k); // the smallest free value in range
            if (v <= (long) x + k) {
                count++;
                last = v;
            }
        }
        return count;
    }
}
