class Solution:
    def countPairs(self, root: Optional[TreeNode], distance: int) -> int:
        order, stack = [], [root]
        while stack:  # parents before children
            node = stack.pop()
            order.append(node)
            stack.extend(child for child in (node.left, node.right) if child)
        empty = [0] * (distance + 1)
        leaves = {}  # node -> count of leaves at distance d below it
        pairs = 0
        for node in reversed(order):  # children before parents
            if not node.left and not node.right:
                leaves[node] = [1] + [0] * distance  # a leaf is at distance 0 from itself
                continue
            l = leaves.get(node.left, empty)
            r = leaves.get(node.right, empty)
            for a in range(distance):
                for b in range(distance - a - 1):  # a + 1 + b + 1 <= distance
                    pairs += l[a] * r[b]  # the path goes up to this node and down again
            leaves[node] = [0] + [l[d] + r[d] for d in range(distance)]  # one step further from the parent
        return pairs
