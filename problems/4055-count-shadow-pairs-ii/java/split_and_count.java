class Solution {
    private int[] nums;
    private int[] sorted; // all values, sorted
    private int[] tree; // Fenwick tree over value ranks
    private long total;

    public int shadowPairs(int[] nums) {
        this.nums = nums;
        sorted = nums.clone();
        Arrays.sort(sorted);
        tree = new int[nums.length + 1];
        total = 0;
        solve(0, nums.length - 1);
        return (int) total;
    }

    private void solve(int lo, int hi) {
        if (lo >= hi) {
            return;
        }
        int mid = (lo + hi) / 2;
        solve(lo, mid);
        solve(mid + 1, hi);
        // left side: cap = smallest value > nums[i] among nums[i + 1 .. mid] (MAX if none)
        List<long[]> left = new ArrayList<>();
        TreeSet<Integer> seen = new TreeSet<>();
        for (int i = mid; i >= lo; i--) {
            Integer above = seen.higher(nums[i]);
            left.add(new long[] {above == null ? Long.MAX_VALUE : above, nums[i]});
            seen.add(nums[i]);
        }
        // right side: floor = largest value < nums[j] among nums[mid + 1 .. j - 1] (MIN if none)
        List<long[]> right = new ArrayList<>();
        seen.clear();
        for (int j = mid + 1; j <= hi; j++) {
            Integer below = seen.lower(nums[j]);
            right.add(new long[] {nums[j], below == null ? Long.MIN_VALUE : below});
            seen.add(nums[j]);
        }
        // count pairs with floor_j <= v_i < v_j <= cap_i
        left.sort((a, b) -> Long.compare(b[0], a[0])); // cap, largest first
        right.sort((a, b) -> Long.compare(b[0], a[0])); // v_j, largest first
        int p = 0;
        List<Integer> added = new ArrayList<>();
        for (long[] r : right) {
            while (p < left.size() && left.get(p)[0] >= r[0]) {
                int rank = below(left.get(p)[1]) + 1; // this i allows partners up to v_j
                add(rank, 1);
                added.add(rank);
                p++;
            }
            total += prefix(below(r[0])) - prefix(below(r[1])); // inserted v_i in [floor_j, v_j)
        }
        for (int rank : added) {
            add(rank, -1); // clean the tree for the next call
        }
    }

    private int below(long v) { // how many values are < v; values < v use ranks 1 .. below(v)
        int l = 0;
        int r = sorted.length;
        while (l < r) {
            int m = (l + r) / 2;
            if (sorted[m] < v) {
                l = m + 1;
            } else {
                r = m;
            }
        }
        return l;
    }

    private void add(int i, int v) {
        for (; i < tree.length; i += i & -i) {
            tree[i] += v;
        }
    }

    private long prefix(int i) {
        long s = 0;
        for (; i > 0; i -= i & -i) {
            s += tree[i];
        }
        return s;
    }
}
