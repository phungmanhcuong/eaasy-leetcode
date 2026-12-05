class Solution:
    def deepestLeavesSum(self, root: Optional[TreeNode]) -> int:
        level = [root]
        while True:
            nxt = [child for node in level for child in (node.left, node.right) if child]
            if not nxt:
                return sum(node.val for node in level)  # this was the deepest level
            level = nxt
