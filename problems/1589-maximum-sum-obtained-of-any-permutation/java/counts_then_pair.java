class Solution {
    public int maxSumRangeQuery(int[] nums, int[][] requests) {
        int n = nums.length;
        int[] count = new int[n + 1];
        for (int[] r : requests) { // difference array: +1 at the start, -1 after the end
            count[r[0]]++;
            count[r[1] + 1]--;
        }
        for (int i = 1; i < n; i++) {
            count[i] += count[i - 1]; // how many requests cover position i
        }
        int[] covered = Arrays.copyOf(count, n);
        Arrays.sort(covered);
        int[] values = nums.clone();
        Arrays.sort(values);
        long total = 0;
        for (int i = 0; i < n; i++) {
            total += (long) covered[i] * values[i]; // biggest number on the busiest position
        }
        return (int) (total % 1_000_000_007);
    }
}
