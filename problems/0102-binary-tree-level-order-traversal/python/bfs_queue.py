class Solution:
    def levelOrder(self, root: Optional[TreeNode]) -> List[List[int]]:
        res = []
        level = [root] if root else []
        while level:
            res.append([node.val for node in level])
            # the next level: the children of this one, left to right
            level = [child for node in level for child in (node.left, node.right) if child]
        return res
