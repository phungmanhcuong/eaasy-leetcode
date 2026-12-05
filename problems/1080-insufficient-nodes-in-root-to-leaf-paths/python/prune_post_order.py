class Solution:
    def sufficientSubset(self, root: Optional[TreeNode], limit: int) -> Optional[TreeNode]:
        keep = {}  # node -> does some root-to-leaf path through it reach the limit
        stack = [(root, limit, False)]
        while stack:  # iterative post-order: the tree may be a chain of 5,000 nodes
            node, remaining, children_done = stack.pop()
            if not node.left and not node.right:
                keep[node] = node.val >= remaining  # a leaf: its path sum is decided here
            elif not children_done:
                stack.append((node, remaining, True))
                for child in (node.left, node.right):
                    if child:
                        stack.append((child, remaining - node.val, False))  # what the rest must still reach
            else:
                if node.left and not keep[node.left]:
                    node.left = None
                if node.right and not keep[node.right]:
                    node.right = None
                keep[node] = bool(node.left or node.right)  # kept iff some path through it survived
        return root if keep[root] else None
