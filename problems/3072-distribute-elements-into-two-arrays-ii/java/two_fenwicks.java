class Solution {
    private int[] sorted;

    public int[] resultArray(int[] nums) {
        int n = nums.length;
        sorted = nums.clone();
        Arrays.sort(sorted);
        int[] tree1 = new int[n + 1]; // counts of arr1's values by rank
        int[] tree2 = new int[n + 1];
        List<Integer> a = new ArrayList<>(List.of(nums[0]));
        List<Integer> b = new ArrayList<>(List.of(nums[1]));
        add(tree1, nums[0]);
        add(tree2, nums[1]);
        for (int i = 2; i < n; i++) {
            int x = nums[i];
            int g1 = a.size() - atMost(tree1, x); // numbers in arr1 bigger than x
            int g2 = b.size() - atMost(tree2, x);
            boolean toFirst = g1 > g2 || (g1 == g2 && a.size() <= b.size()); // ties: the shorter list, then arr1
            if (toFirst) {
                a.add(x);
                add(tree1, x);
            } else {
                b.add(x);
                add(tree2, x);
            }
        }
        int[] res = new int[n];
        int k = 0;
        for (int x : a) {
            res[k++] = x;
        }
        for (int x : b) {
            res[k++] = x;
        }
        return res;
    }

    private int rank(int x) { // 1-based rank of the last copy of x
        int lo = 0;
        int hi = sorted.length;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (sorted[mid] <= x) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }

    private void add(int[] tree, int x) {
        for (int i = rank(x); i < tree.length; i += i & -i) {
            tree[i]++;
        }
    }

    private int atMost(int[] tree, int x) { // how many values in the tree are <= x
        int s = 0;
        for (int i = rank(x); i > 0; i -= i & -i) {
            s += tree[i];
        }
        return s;
    }
}
