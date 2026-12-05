class Solution:
    def pathSum(self, root: Optional[TreeNode], targetSum: int) -> int:
        seen = defaultdict(int)  # prefix sum -> how many ancestors (root path) have it
        seen[0] = 1  # the empty prefix: a path may start at the root

        def count(node: Optional[TreeNode], prefix: int) -> int:
            if not node:
                return 0
            prefix += node.val  # sum from the root down to this node
            # a path ending here with the right sum starts just below an ancestor whose prefix is prefix - target
            res = seen[prefix - targetSum]
            seen[prefix] += 1
            res += count(node.left, prefix) + count(node.right, prefix)
            seen[prefix] -= 1  # leaving the node: its prefix is no longer on the path
            return res

        return count(root, 0)
