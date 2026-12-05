class Solution:
    def widthOfBinaryTree(self, root: Optional[TreeNode]) -> int:
        level = [(root, 0)]  # (node, position within its level)
        best = 0
        while level:
            first = level[0][1]
            best = max(best, level[-1][1] - first + 1)
            nxt = []
            for node, pos in level:
                rel = pos - first  # renumber from the leftmost node: positions stay small
                if node.left:
                    nxt.append((node.left, 2 * rel))
                if node.right:
                    nxt.append((node.right, 2 * rel + 1))
            level = nxt
        return best
