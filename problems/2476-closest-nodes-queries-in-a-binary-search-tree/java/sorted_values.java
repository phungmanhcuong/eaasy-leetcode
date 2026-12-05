class Solution {
    public List<List<Integer>> closestNodes(TreeNode root, List<Integer> queries) {
        List<Integer> vals = new ArrayList<>(); // in-order: sorted
        Deque<TreeNode> stack = new ArrayDeque<>();
        for (TreeNode cur = root; cur != null || !stack.isEmpty(); ) {
            while (cur != null) {
                stack.push(cur);
                cur = cur.left;
            }
            cur = stack.pop();
            vals.add(cur.val);
            cur = cur.right;
        }
        List<List<Integer>> res = new ArrayList<>();
        for (int q : queries) {
            int lo = 0;
            int hi = vals.size();
            while (lo < hi) { // the first value >= q
                int mid = (lo + hi) / 2;
                if (vals.get(mid) < q) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            int ceil = lo < vals.size() ? vals.get(lo) : -1;
            int floor = lo < vals.size() && vals.get(lo) == q ? q : lo > 0 ? vals.get(lo - 1) : -1;
            res.add(List.of(floor, ceil));
        }
        return res;
    }
}
