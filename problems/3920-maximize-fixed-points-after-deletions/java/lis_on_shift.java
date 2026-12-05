class Solution {
    public int maxFixedPoints(int[] nums) {
        List<long[]> items = new ArrayList<>(); // {shift = i - v, value v}
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] <= i) { // enough elements before it to delete
                items.add(new long[] {i - nums[i], nums[i]});
            }
        }
        items.sort((a, b) -> a[0] != b[0] ? Long.compare(a[0], b[0]) : Long.compare(a[1], b[1]));
        long[] tails = new long[items.size()]; // smallest last value of a chain of each length
        int len = 0;
        for (long[] it : items) {
            long v = it[1];
            int lo = 0;
            int hi = len;
            while (lo < hi) { // first tail >= v (values must strictly increase)
                int mid = (lo + hi) / 2;
                if (tails[mid] < v) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            tails[lo] = v;
            if (lo == len) {
                len++;
            }
        }
        return len;
    }
}
