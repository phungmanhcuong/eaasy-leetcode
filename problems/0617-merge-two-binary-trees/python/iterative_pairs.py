class Solution:
    def mergeTrees(self, root1: Optional[TreeNode], root2: Optional[TreeNode]) -> Optional[TreeNode]:
        if not root1:
            return root2
        if not root2:
            return root1
        stack = [(root1, root2)]  # pairs of nodes at the same position; both exist
        while stack:
            a, b = stack.pop()
            a.val += b.val  # the first tree becomes the result
            if not a.left:
                a.left = b.left  # adopt the whole subtree of the second tree
            elif b.left:
                stack.append((a.left, b.left))
            if not a.right:
                a.right = b.right
            elif b.right:
                stack.append((a.right, b.right))
        return root1
