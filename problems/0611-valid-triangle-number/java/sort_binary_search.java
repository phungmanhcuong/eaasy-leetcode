class Solution {
    public int triangleNumber(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int n = a.length;
        int count = 0;
        for (int i = 0; i < n - 2; i++) {
            if (a[i] == 0) {
                continue; // a side of length 0 cannot be part of a triangle
            }
            for (int j = i + 1; j < n - 1; j++) {
                int limit = a[i] + a[j]; // the third side must be shorter than this
                int lo = j + 1;
                int hi = n; // first index >= j + 1 whose value is >= limit
                while (lo < hi) {
                    int mid = (lo + hi) >>> 1;
                    if (a[mid] < limit) {
                        lo = mid + 1;
                    } else {
                        hi = mid;
                    }
                }
                count += lo - (j + 1);
            }
        }
        return count;
    }
}
