class Solution:
    def sumEvenGrandparent(self, root: Optional[TreeNode]) -> int:
        total = 0
        stack = [(root, 1, 1)]  # (node, parent value, grandparent value); 1 stands in for "none"
        while stack:
            node, parent, grand = stack.pop()
            if grand % 2 == 0:
                total += node.val
            for child in (node.left, node.right):
                if child:
                    stack.append((child, node.val, parent))
        return total
