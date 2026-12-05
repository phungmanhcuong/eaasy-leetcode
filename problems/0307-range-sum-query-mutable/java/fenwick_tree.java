class NumArray {
    private final int[] nums; // the current values
    private final int[] tree; // tree[i] (1-based): sum of the lowbit(i) values that end at position i
    private final int n;

    public NumArray(int[] nums) {
        this.n = nums.length;
        this.nums = nums.clone();
        tree = new int[n + 1];
        for (int i = 1; i <= n; i++) { // O(n) build: push each node's total to its parent
            tree[i] += nums[i - 1];
            int parent = i + (i & -i);
            if (parent <= n) {
                tree[parent] += tree[i];
            }
        }
    }

    public void update(int index, int val) {
        int delta = val - nums[index];
        nums[index] = val;
        for (int i = index + 1; i <= n; i += i & -i) { // every node whose range contains the position
            tree[i] += delta;
        }
    }

    public int sumRange(int left, int right) {
        return prefix(right + 1) - prefix(left);
    }

    /** Sum of the first `count` values. */
    private int prefix(int count) {
        int sum = 0;
        for (int i = count; i > 0; i -= i & -i) { // strip the lowest set bit: at most log n ranges
            sum += tree[i];
        }
        return sum;
    }
}
