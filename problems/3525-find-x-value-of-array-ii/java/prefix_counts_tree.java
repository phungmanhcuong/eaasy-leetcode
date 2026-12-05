class Solution {
    private int k;
    private int size;
    private int[] prod; // product of the node's range mod k
    private int[][] cnt; // cnt[node][r]: prefixes of the node's range whose product mod k is r

    public int[] resultArray(int[] nums, int k, int[][] queries) {
        this.k = k;
        int n = nums.length;
        size = 1;
        while (size < n) {
            size *= 2;
        }
        prod = new int[2 * size];
        cnt = new int[2 * size][k];
        Arrays.fill(prod, 1 % k); // empty leaves act as "nothing"
        for (int i = 0; i < n; i++) {
            setLeaf(i, nums[i]);
        }
        for (int i = size - 1; i >= 1; i--) {
            pull(i);
        }
        int[] res = new int[queries.length];
        for (int t = 0; t < queries.length; t++) {
            int[] q = queries[t];
            setLeaf(q[0], q[1]); // update first
            for (int p = (q[0] + size) / 2; p >= 1; p /= 2) {
                pull(p);
            }
            res[t] = query(q[2], n - 1)[1 + q[3]]; // prefixes of nums[start ..] with remainder x
        }
        return res;
    }

    private void setLeaf(int i, int v) {
        int p = i + size;
        Arrays.fill(cnt[p], 0);
        prod[p] = v % k;
        cnt[p][v % k] = 1;
    }

    private void pull(int p) {
        int l = 2 * p;
        int r = l + 1;
        prod[p] = prod[l] * prod[r] % k;
        for (int x = 0; x < k; x++) {
            cnt[p][x] = cnt[l][x];
        }
        for (int x = 0; x < k; x++) {
            cnt[p][prod[l] * x % k] += cnt[r][x]; // a prefix reaching into the right part
        }
    }

    /** Combined {product, counts...} of positions lo .. hi, left to right. */
    private int[] query(int lo, int hi) {
        int[] left = identity();
        int[] right = identity();
        int l = lo + size;
        int r = hi + size + 1;
        while (l < r) {
            if ((l & 1) == 1) {
                left = combine(left, node(l++));
            }
            if ((r & 1) == 1) {
                right = combine(node(--r), right);
            }
            l /= 2;
            r /= 2;
        }
        return combine(left, right);
    }

    private int[] identity() {
        int[] a = new int[k + 1];
        a[0] = 1 % k; // product 1, no prefixes
        return a;
    }

    private int[] node(int p) {
        int[] a = new int[k + 1];
        a[0] = prod[p];
        for (int x = 0; x < k; x++) {
            a[1 + x] = cnt[p][x];
        }
        return a;
    }

    private int[] combine(int[] a, int[] b) {
        int[] c = new int[k + 1];
        c[0] = a[0] * b[0] % k;
        for (int x = 0; x < k; x++) {
            c[1 + x] += a[1 + x];
            c[1 + a[0] * x % k] += b[1 + x];
        }
        return c;
    }
}
