class Solution:
    def closestNodes(self, root: Optional[TreeNode], queries: List[int]) -> List[List[int]]:
        vals, stack, cur = [], [], root  # in-order: sorted
        while cur or stack:
            while cur:
                stack.append(cur)
                cur = cur.left
            cur = stack.pop()
            vals.append(cur.val)
            cur = cur.right
        res = []
        for q in queries:
            i = bisect_left(vals, q)  # the first value >= q
            ceil = vals[i] if i < len(vals) else -1
            floor = q if i < len(vals) and vals[i] == q else (vals[i - 1] if i else -1)
            res.append([floor, ceil])
        return res
