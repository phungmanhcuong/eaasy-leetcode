class Solution:
    def btreeGameWinningMove(self, root: Optional[TreeNode], n: int, x: int) -> bool:
        def size(node: Optional[TreeNode]) -> int:
            count = 0
            stack = [node] if node else []
            while stack:
                cur = stack.pop()
                count += 1
                stack.extend(child for child in (cur.left, cur.right) if child)
            return count

        stack = [root]
        while True:  # locate the first player's node
            node = stack.pop()
            if node.val == x:
                break
            stack.extend(child for child in (node.left, node.right) if child)
        left, right = size(node.left), size(node.right)
        above = n - left - right - 1  # everything reached through x's parent
        return max(left, right, above) > n // 2  # n is odd: more than half means a strict majority
