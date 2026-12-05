class Solution:
    def zigzagLevelOrder(self, root: Optional[TreeNode]) -> List[List[int]]:
        res = []
        level = [root] if root else []
        while level:
            values = [node.val for node in level]  # the walk itself always goes left to right
            res.append(values if len(res) % 2 == 0 else values[::-1])  # only the output alternates
            level = [child for node in level for child in (node.left, node.right) if child]
        return res
