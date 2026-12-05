class Solution:
    def rightSideView(self, root: Optional[TreeNode]) -> List[int]:
        res = []
        level = [root] if root else []
        while level:
            res.append(level[-1].val)  # the last node of this level is the one seen from the right
            level = [child for node in level for child in (node.left, node.right) if child]
        return res
