class Solution:
    def maxLevelSum(self, root: Optional[TreeNode]) -> int:
        best_level, best_sum = 1, -inf
        level, nodes = 1, [root]
        while nodes:
            total = sum(node.val for node in nodes)
            if total > best_sum:  # strict: on a tie the smaller level stays
                best_level, best_sum = level, total
            nodes = [child for node in nodes for child in (node.left, node.right) if child]
            level += 1
        return best_level
