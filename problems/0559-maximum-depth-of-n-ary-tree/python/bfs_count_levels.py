class Solution:
    def maxDepth(self, root: "Node") -> int:
        depth = 0
        level = [root] if root else []
        while level:
            depth += 1
            level = [child for node in level for child in node.children]
        return depth
