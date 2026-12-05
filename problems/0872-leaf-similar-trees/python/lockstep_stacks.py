class Solution:
    def leafSimilar(self, root1: Optional[TreeNode], root2: Optional[TreeNode]) -> bool:
        def leaves(root: Optional[TreeNode]):
            """Yields the leaf values from left to right, one at a time."""
            stack = [root]
            while stack:
                node = stack.pop()
                if node.right:
                    stack.append(node.right)
                if node.left:
                    stack.append(node.left)  # pushed last, so it is explored first
                if not node.left and not node.right:
                    yield node.val

        # zip_longest pads the shorter sequence with None: unequal lengths compare unequal
        return all(a == b for a, b in zip_longest(leaves(root1), leaves(root2)))
