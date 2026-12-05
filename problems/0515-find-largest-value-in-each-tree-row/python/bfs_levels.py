class Solution:
    def largestValues(self, root: Optional[TreeNode]) -> List[int]:
        res = []
        level = [root] if root else []
        while level:
            res.append(max(node.val for node in level))
            level = [child for node in level for child in (node.left, node.right) if child]
        return res
