class Solution:
    def maxSumBST(self, root: Optional[TreeNode]) -> int:
        best = 0  # the empty tree is a BST with sum 0
        info = {None: (True, inf, -inf, 0)}  # node -> (is BST, min, max, sum); empty fits under any parent
        order, stack = [], [root]
        while stack:  # parents before children ...
            node = stack.pop()
            order.append(node)
            stack.extend(child for child in (node.left, node.right) if child)
        for node in reversed(order):  # ... so children are handled first
            lb, lmin, lmax, lsum = info[node.left]
            rb, rmin, rmax, rsum = info[node.right]
            if lb and rb and lmax < node.val < rmin:
                total = lsum + rsum + node.val
                best = max(best, total)
                info[node] = (True, min(lmin, node.val), max(rmax, node.val), total)
            else:
                info[node] = (False, 0, 0, 0)  # not a BST, so no ancestor can be one either
        return best
