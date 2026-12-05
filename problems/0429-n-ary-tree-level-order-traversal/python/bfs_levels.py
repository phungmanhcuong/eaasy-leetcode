class Solution:
    def levelOrder(self, root: "Node") -> List[List[int]]:
        res = []
        level = [root] if root else []
        while level:
            res.append([node.val for node in level])
            level = [child for node in level for child in node.children]  # the next level, left to right
        return res
