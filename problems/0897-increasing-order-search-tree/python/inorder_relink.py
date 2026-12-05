class Solution:
    def increasingBST(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        dummy = TreeNode(0)  # its right child will be the smallest node
        tail = dummy  # the last node of the chain built so far

        def inorder(node: Optional[TreeNode]) -> None:
            nonlocal tail
            if not node:
                return
            inorder(node.left)
            node.left = None  # its left subtree has been moved into the chain already
            tail.right = node
            tail = node
            inorder(node.right)  # the right pointer is read here, before any later node overwrites it

        inorder(root)
        return dummy.right
