class Solution:
    def maxProduct(self, root: Optional[TreeNode]) -> int:
        sums = []
        order = []
        stack = [root]
        while stack:  # list the nodes, parents before children
            node = stack.pop()
            order.append(node)
            stack.extend(child for child in (node.left, node.right) if child)
        subtotal = {}
        for node in reversed(order):  # children before parents
            subtotal[node] = node.val + subtotal.get(node.left, 0) + subtotal.get(node.right, 0)
            sums.append(subtotal[node])
        total = subtotal[root]
        # cut the edge above each subtree; take the modulus only at the end, or the comparison is spoiled
        return max(s * (total - s) for s in sums) % 1_000_000_007
