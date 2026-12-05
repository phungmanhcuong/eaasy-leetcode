class Solution:
    def smallestFromLeaf(self, root: Optional[TreeNode]) -> str:
        best = None
        stack = [(root, chr(97 + root.val))]  # (node, the string from the node up to the root)
        while stack:
            node, s = stack.pop()
            if not node.left and not node.right:
                if best is None or s < best:
                    best = s  # only complete leaf-to-root strings are compared
            for child in (node.left, node.right):
                if child:
                    stack.append((child, chr(97 + child.val) + s))
        return best
