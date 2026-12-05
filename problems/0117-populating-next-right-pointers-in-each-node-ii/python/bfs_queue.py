class Solution:
    def connect(self, root: "Node") -> "Node":
        level = [root] if root else []
        while level:
            for a, b in zip(level, level[1:]):
                a.next = b
            level = [child for node in level for child in (node.left, node.right) if child]
        return root
