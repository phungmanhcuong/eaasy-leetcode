class Solution:
    def minDepth(self, root: Optional[TreeNode]) -> int:
        if not root:
            return 0
        level = [root]
        depth = 1
        while True:
            for node in level:
                if not node.left and not node.right:
                    return depth  # levels are visited in order of depth: the first leaf is the nearest
            level = [child for node in level for child in (node.left, node.right) if child]
            depth += 1
