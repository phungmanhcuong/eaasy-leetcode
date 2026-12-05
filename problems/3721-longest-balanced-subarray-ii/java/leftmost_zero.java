class Solution {
    private int[] mn;
    private int[] mx;
    private int[] lazy;

    public int longestBalanced(int[] nums) {
        int n = nums.length;
        mn = new int[4 * n];
        mx = new int[4 * n];
        lazy = new int[4 * n];
        Map<Integer, Integer> last = new HashMap<>(); // previous position of each value
        int best = 0;
        for (int r = 0; r < n; r++) {
            int p = last.getOrDefault(nums[r], -1);
            int d = nums[r] % 2 != 0 ? 1 : -1; // odd counts +1, even counts -1
            add(1, 0, n - 1, p + 1, r, d); // new for every start after its previous copy
            last.put(nums[r], r);
            int l = leftmostZero(1, 0, n - 1, r);
            if (l != -1) {
                best = Math.max(best, r - l + 1);
            }
        }
        return best;
    }

    private void add(int node, int lo, int hi, int a, int b, int d) {
        if (b < lo || hi < a) {
            return;
        }
        if (a <= lo && hi <= b) {
            mn[node] += d;
            mx[node] += d;
            lazy[node] += d;
            return;
        }
        push(node);
        int mid = (lo + hi) / 2;
        add(2 * node, lo, mid, a, b, d);
        add(2 * node + 1, mid + 1, hi, a, b, d);
        mn[node] = Math.min(mn[2 * node], mn[2 * node + 1]);
        mx[node] = Math.max(mx[2 * node], mx[2 * node + 1]);
    }

    private void push(int node) {
        for (int c = 2 * node; c <= 2 * node + 1; c++) {
            mn[c] += lazy[node];
            mx[c] += lazy[node];
            lazy[c] += lazy[node];
        }
        lazy[node] = 0;
    }

    /** Leftmost start in [0, r] with value 0 (values of neighbours differ by at most 1). */
    private int leftmostZero(int node, int lo, int hi, int r) {
        if (lo > r || mn[node] > 0 || mx[node] < 0) {
            return -1; // no 0 here: the values skip no number, so 0 lies between min and max
        }
        if (lo == hi) {
            return lo;
        }
        push(node);
        int mid = (lo + hi) / 2;
        int left = leftmostZero(2 * node, lo, mid, r);
        return left != -1 ? left : leftmostZero(2 * node + 1, mid + 1, hi, r);
    }
}
