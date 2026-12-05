class Solution {
    private long[] tree;
    private int size;

    public long countMajoritySubarrays(int[] nums, int target) {
        int n = nums.length;
        size = 2 * n + 2;
        tree = new long[size + 1];
        int prefix = n + 1; // shifted so it stays positive (prefix sums range from -n to n)
        add(prefix);
        long count = 0;
        for (int x : nums) {
            prefix += x == target ? 1 : -1;
            count += query(prefix - 1); // earlier prefixes that are smaller: positive score
            add(prefix);
        }
        return count;
    }

    private void add(int i) {
        for (; i <= size; i += i & -i) {
            tree[i]++;
        }
    }

    private long query(int i) {
        long s = 0;
        for (; i > 0; i -= i & -i) {
            s += tree[i];
        }
        return s;
    }
}
