class Solution:
    def countNodes(self, root: Optional[TreeNode]) -> int:
        if not root:
            return 0
        depth = 0  # number of edges from the root down to the last level
        node = root.left
        while node:
            depth += 1
            node = node.left
        if depth == 0:
            return 1

        def exists(index: int) -> bool:
            """Is there a node at position `index` of the last level? The bits of index spell the path."""
            node = root
            for bit in range(depth - 1, -1, -1):
                node = node.right if index >> bit & 1 else node.left
                if not node:
                    return False
            return True

        # the last level has positions 0 .. 2^depth - 1; find the last one that holds a node
        lo, hi = 0, (1 << depth) - 1
        while lo < hi:
            mid = (lo + hi + 1) // 2
            if exists(mid):
                lo = mid
            else:
                hi = mid - 1
        return (1 << depth) - 1 + lo + 1  # all upper levels + the nodes of the last level
