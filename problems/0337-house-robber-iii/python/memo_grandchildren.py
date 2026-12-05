class Solution:
    def rob(self, root: Optional[TreeNode]) -> int:
        memo = {}  # node -> best total in its subtree

        def best(node: Optional[TreeNode]) -> int:
            if not node:
                return 0
            if node in memo:
                return memo[node]
            take = node.val  # rob this house: continue with the grandchildren
            if node.left:
                take += best(node.left.left) + best(node.left.right)
            if node.right:
                take += best(node.right.left) + best(node.right.right)
            skip = best(node.left) + best(node.right)  # leave it: continue with the children
            memo[node] = max(take, skip)
            return memo[node]

        return best(root)
