class Solution {
    private final Map<Integer, Integer> parent = new HashMap<>();
    private final Map<Integer, Integer> size = new HashMap<>();

    public int longestConsecutive(int[] nums) {
        for (int x : nums) {
            parent.putIfAbsent(x, x);
            size.putIfAbsent(x, 1);
        }
        int best = nums.length == 0 ? 0 : 1;
        for (int x : parent.keySet()) {
            if (x != Integer.MAX_VALUE && parent.containsKey(x + 1)) {
                best = Math.max(best, union(x, x + 1)); // x and x + 1 belong to the same run
            }
        }
        return best;
    }

    private int find(int x) {
        int root = x;
        while (parent.get(root) != root) {
            root = parent.get(root);
        }
        while (parent.get(x) != root) { // path compression
            int next = parent.get(x);
            parent.put(x, root);
            x = next;
        }
        return root;
    }

    /** Joins the two groups and returns the size of the result. */
    private int union(int a, int b) {
        int ra = find(a);
        int rb = find(b);
        if (ra == rb) {
            return size.get(ra);
        }
        if (size.get(ra) < size.get(rb)) { // attach the smaller group under the larger
            int tmp = ra;
            ra = rb;
            rb = tmp;
        }
        parent.put(rb, ra);
        size.put(ra, size.get(ra) + size.get(rb));
        return size.get(ra);
    }
}
