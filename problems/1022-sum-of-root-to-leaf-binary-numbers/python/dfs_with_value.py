class Solution:
    def sumRootToLeaf(self, root: Optional[TreeNode]) -> int:
        total = 0
        stack = [(root, root.val)]  # (node, the number read from the root down to it)
        while stack:
            node, value = stack.pop()
            if not node.left and not node.right:
                total += value
            for child in (node.left, node.right):
                if child:
                    stack.append((child, value * 2 + child.val))  # append one bit
        return total
