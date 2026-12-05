class Solution:
    def evaluateTree(self, root: Optional[TreeNode]) -> bool:
        if not root.left:
            return root.val == 1  # a leaf: 0 is false, 1 is true
        a, b = self.evaluateTree(root.left), self.evaluateTree(root.right)
        return (a or b) if root.val == 2 else (a and b)  # 2 is OR, 3 is AND
