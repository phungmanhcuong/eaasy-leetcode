class Solution:
    def reverseOddLevels(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        level, depth = [root], 0
        while level:
            if depth % 2 == 1:  # reverse the values on odd levels
                values = [v.val for v in level][::-1]
                for node, value in zip(level, values):
                    node.val = value
            level = [c for v in level for c in (v.left, v.right) if c]
            depth += 1
        return root
