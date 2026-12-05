class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;
        int[] u = Arrays.stream(nums).distinct().sorted().toArray(); // duplicates must change anyway
        int keep = 0;
        int left = 0;
        for (int right = 0; right < u.length; right++) {
            while (u[right] - u[left] > n - 1) { // the final range has width n - 1
                left++;
            }
            keep = Math.max(keep, right - left + 1);
        }
        return n - keep;
    }
}
