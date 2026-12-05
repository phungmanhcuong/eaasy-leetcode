class Solution:
    def isValidBST(self, root: Optional[TreeNode]) -> bool:
        stack = []
        node = root
        prev = None  # the value visited just before, in inorder
        while node or stack:
            while node:
                stack.append(node)
                node = node.left
            node = stack.pop()
            if prev is not None and node.val <= prev:
                return False  # the inorder sequence must rise strictly
            prev = node.val
            node = node.right
        return True
