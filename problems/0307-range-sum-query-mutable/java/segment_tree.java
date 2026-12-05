class NumArray {
    private final int[] tree; // leaves at tree[n..2n-1]; tree[i] = tree[2i] + tree[2i+1]
    private final int n;

    public NumArray(int[] nums) {
        n = nums.length;
        tree = new int[2 * n];
        System.arraycopy(nums, 0, tree, n, n);
        for (int i = n - 1; i >= 1; i--) {
            tree[i] = tree[2 * i] + tree[2 * i + 1];
        }
    }

    public void update(int index, int val) {
        int i = index + n;
        tree[i] = val;
        for (i /= 2; i >= 1; i /= 2) { // recompute the ancestors
            tree[i] = tree[2 * i] + tree[2 * i + 1];
        }
    }

    public int sumRange(int left, int right) {
        int sum = 0;
        int lo = left + n;
        int hi = right + n + 1; // half-open range of leaves [lo, hi)
        while (lo < hi) {
            if ((lo & 1) == 1) {
                sum += tree[lo++]; // lo is a right child: take it and step past it
            }
            if ((hi & 1) == 1) {
                sum += tree[--hi]; // hi is a right child: its left sibling is the last node inside
            }
            lo /= 2;
            hi /= 2;
        }
        return sum;
    }
}
