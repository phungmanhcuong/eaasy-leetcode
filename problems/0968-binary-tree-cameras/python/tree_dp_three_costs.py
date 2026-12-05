class Solution:
    def minCameraCover(self, root: Optional[TreeNode]) -> int:
        # costs for a subtree with everything below its root covered:
        # (camera on the root, root covered by a child's camera, root not covered: the parent must do it)
        costs = {None: (inf, 0, 0)}  # nothing to cover; a camera on an absent node is impossible
        stack = [(root, False)]
        while stack:  # iterative post-order
            node, children_done = stack.pop()
            if not node:
                continue
            if not children_done:
                stack.append((node, True))
                stack.append((node.left, False))
                stack.append((node.right, False))
                continue
            l, r = costs[node.left], costs[node.right]
            min_l, min_r = min(l[0], l[1]), min(r[0], r[1])
            camera = 1 + min(min_l, l[2]) + min(min_r, r[2])  # children may be in any state
            covered = min(l[0] + min_r, r[0] + min_l)  # at least one child has a camera
            waiting = l[1] + r[1]  # children covered from below, without a camera
            costs[node] = (camera, covered, waiting)
        return min(costs[root][0], costs[root][1])  # the root cannot wait for a parent
