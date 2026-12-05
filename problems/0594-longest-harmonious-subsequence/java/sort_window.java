class Solution {
    public int findLHS(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int best = 0;
        int left = 0;
        for (int right = 0; right < a.length; right++) {
            while (a[right] - a[left] > 1) {
                left++; // the window may span at most two neighbouring values
            }
            if (a[right] - a[left] == 1) {
                best = Math.max(best, right - left + 1);
            }
        }
        return best;
    }
}
