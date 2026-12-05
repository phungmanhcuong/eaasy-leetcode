class Solution:
    def connect(self, root: "Optional[Node]") -> "Optional[Node]":
        level = [root] if root else []
        while level:
            for a, b in zip(level, level[1:]):
                a.next = b  # neighbours inside the level
            level = [child for node in level for child in (node.left, node.right) if child]
        return root
