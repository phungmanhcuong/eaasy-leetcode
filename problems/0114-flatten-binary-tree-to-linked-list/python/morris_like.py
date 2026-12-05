class Solution:
    def flatten(self, root: Optional[TreeNode]) -> None:
        node = root
        while node:
            if node.left:
                # the last node of the left subtree in preorder: its rightmost node
                last = node.left
                while last.right:
                    last = last.right
                last.right = node.right  # the right subtree continues after the left subtree
                node.right = node.left  # the left subtree becomes the right one
                node.left = None
            node = node.right
