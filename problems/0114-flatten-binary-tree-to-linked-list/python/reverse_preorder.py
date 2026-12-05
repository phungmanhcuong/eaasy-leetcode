class Solution:
    def flatten(self, root: Optional[TreeNode]) -> None:
        nxt = None  # the node that follows the current one in the flattened list

        def walk(node: Optional[TreeNode]) -> None:
            nonlocal nxt
            if not node:
                return
            walk(node.right)  # right, left, node: the exact reverse of preorder
            walk(node.left)
            node.right = nxt
            node.left = None
            nxt = node

        walk(root)
