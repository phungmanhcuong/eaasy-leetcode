class Solution:
    def sumOfLeftLeaves(self, root: Optional[TreeNode]) -> int:
        if not root:
            return 0
        total = 0
        stack = [root]
        while stack:
            node = stack.pop()
            left = node.left
            if left:
                if not left.left and not left.right:
                    total += left.val  # decided from the parent's side: the left child is a leaf
                else:
                    stack.append(left)
            if node.right:
                stack.append(node.right)
        return total
