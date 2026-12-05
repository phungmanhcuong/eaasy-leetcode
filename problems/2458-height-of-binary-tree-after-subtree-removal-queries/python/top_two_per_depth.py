class Solution:
    def treeQueries(self, root: Optional[TreeNode], queries: List[int]) -> List[int]:
        depth, height = {root.val: 0}, {}  # height: edges from the node down to its deepest leaf
        order, stack = [], [root]  # order: parents before children
        while stack:
            v = stack.pop()
            order.append(v)
            for c in (v.left, v.right):
                if c:
                    depth[c.val] = depth[v.val] + 1
                    stack.append(c)
        for v in reversed(order):  # children before parents
            height[v.val] = max((height[c.val] + 1 for c in (v.left, v.right) if c), default=0)
        top = defaultdict(lambda: [-1, -1])  # depth -> best two values of depth + height
        for v in order:
            d = depth[v.val]
            through = d + height[v.val]  # the longest root path through v
            t = top[d]
            if through > t[0]:
                t[0], t[1] = through, t[0]
            elif through > t[1]:
                t[1] = through
        res = []
        for v in queries:
            d = depth[v]
            t = top[d]
            other = t[1] if t[0] == d + height[v] else t[0]  # the best path not through v
            res.append(other if other >= 0 else d - 1)  # nobody else at this depth: the parent is deepest
        return res
