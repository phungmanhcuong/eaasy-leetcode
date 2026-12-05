class Solution {
    public int countElements(int[] nums, int k) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int n = a.length;
        int count = 0;
        for (int x : nums) {
            int lo = 0;
            int hi = n;
            while (lo < hi) { // first position with a value bigger than x
                int mid = (lo + hi) / 2;
                if (a[mid] <= x) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            if (n - lo >= k) { // at least k numbers are bigger
                count++;
            }
        }
        return count;
    }
}
