class Solution {
    public int partitionArray(int[] nums, int k) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int groups = 0;
        long start = Long.MIN_VALUE; // the smallest number in the current group
        for (int x : a) {
            if (groups == 0 || x - start > k) {
                groups++; // x does not fit: it starts a new group
                start = x;
            }
        }
        return groups;
    }
}
