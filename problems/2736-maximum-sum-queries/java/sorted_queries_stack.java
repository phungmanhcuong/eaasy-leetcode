class Solution {
    public int[] maximumSumQueries(int[] nums1, int[] nums2, int[][] queries) {
        int n = nums1.length;
        Integer[] pairs = new Integer[n];
        for (int i = 0; i < n; i++) {
            pairs[i] = i;
        }
        Arrays.sort(pairs, (a, b) -> nums1[b] - nums1[a]); // largest nums1 first
        Integer[] order = new Integer[queries.length];
        for (int i = 0; i < order.length; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> queries[b][0] - queries[a][0]); // largest x first
        int[] stackB = new int[n]; // nums2 values, rising from bottom to top
        int[] stackS = new int[n]; // sums, falling from bottom to top
        int top = 0;
        int p = 0;
        int[] res = new int[queries.length];
        for (int qi : order) {
            int x = queries[qi][0];
            int y = queries[qi][1];
            while (p < n && nums1[pairs[p]] >= x) { // these pairs now satisfy nums1 >= x
                int b = nums2[pairs[p]];
                int s = nums1[pairs[p]] + b;
                p++;
                while (top > 0 && stackS[top - 1] <= s) {
                    top--; // beaten on sum by a pair with a bigger nums2: never useful again
                }
                if (top == 0 || stackB[top - 1] < b) {
                    stackB[top] = b;
                    stackS[top] = s;
                    top++;
                }
            }
            int lo = 0;
            int hi = top;
            while (lo < hi) { // the first entry with nums2 >= y has the biggest sum among those
                int mid = (lo + hi) / 2;
                if (stackB[mid] < y) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            res[qi] = lo < top ? stackS[lo] : -1;
        }
        return res;
    }
}
