class Solution {
    public int numFriendRequests(int[] ages) {
        int[] a = ages.clone();
        Arrays.sort(a);
        int n = a.length;
        int requests = 0;
        for (int i = 0; i < n; i++) {
            int x = a[i];
            // receivers have an age y with 0.5 * x + 7 < y <= x
            int lo = firstIndexWhere(a, x); // first index with 2 * age > x + 14
            int hi = firstGreater(a, x); // one past the last person of age x
            if (hi - lo > 1) {
                requests += hi - lo - 1; // everyone in the range except the sender
            }
        }
        return requests;
    }

    /** First index whose age y satisfies 2 * y > x + 14 (rule 1 without fractions). */
    private int firstIndexWhere(int[] a, int x) {
        int lo = 0;
        int hi = a.length;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (2 * a[mid] > x + 14) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    /** First index whose age is greater than x. */
    private int firstGreater(int[] a, int x) {
        int lo = 0;
        int hi = a.length;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (a[mid] > x) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }
}
