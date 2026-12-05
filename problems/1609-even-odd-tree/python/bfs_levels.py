class Solution:
    def isEvenOddTree(self, root: Optional[TreeNode]) -> bool:
        level = [root]
        even = True  # level 0 is even
        while level:
            values = [node.val for node in level]
            if even:  # odd values, strictly increasing
                ok = all(v % 2 == 1 for v in values) and all(a < b for a, b in zip(values, values[1:]))
            else:  # even values, strictly decreasing
                ok = all(v % 2 == 0 for v in values) and all(a > b for a, b in zip(values, values[1:]))
            if not ok:
                return False
            level = [child for node in level for child in (node.left, node.right) if child]
            even = not even
        return True
