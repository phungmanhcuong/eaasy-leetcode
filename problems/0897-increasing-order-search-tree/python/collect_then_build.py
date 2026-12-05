class Solution:
    def increasingBST(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        values = []
        stack = []
        node = root
        while node or stack:  # iterative inorder
            while node:
                stack.append(node)
                node = node.left
            node = stack.pop()
            values.append(node.val)
            node = node.right
        dummy = tail = TreeNode(0)
        for v in values:
            tail.right = TreeNode(v)
            tail = tail.right
        return dummy.right
