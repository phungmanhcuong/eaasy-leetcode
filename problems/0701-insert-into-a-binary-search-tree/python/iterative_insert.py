class Solution:
    def insertIntoBST(self, root: Optional[TreeNode], val: int) -> Optional[TreeNode]:
        leaf = TreeNode(val)
        if not root:
            return leaf
        node = root
        while True:
            if val < node.val:
                if not node.left:
                    node.left = leaf
                    break
                node = node.left
            else:
                if not node.right:
                    node.right = leaf
                    break
                node = node.right
        return root
