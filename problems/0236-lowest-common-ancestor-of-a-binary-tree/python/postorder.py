class Solution:
    def lowestCommonAncestor(self, root: "TreeNode", p: "TreeNode", q: "TreeNode") -> "TreeNode":
        """Returns the LCA if both targets are below root; the one target below root if only one is; else None."""
        if root is None or root is p or root is q:
            return root  # a target is found: nothing below it can be a better answer
        left = self.lowestCommonAncestor(root.left, p, q)
        right = self.lowestCommonAncestor(root.right, p, q)
        if left and right:
            return root  # one target on each side: this node is where their paths meet
        return left or right  # pass up whatever was found (or None)
