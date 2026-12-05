class Solution:
    def kthSmallest(self, root: Optional[TreeNode], k: int) -> int:
        def count(node: Optional[TreeNode]) -> int:
            return 1 + count(node.left) + count(node.right) if node else 0

        left = count(root.left)  # how many values are smaller than the root
        if k <= left:
            return self.kthSmallest(root.left, k)
        if k == left + 1:
            return root.val
        return self.kthSmallest(root.right, k - left - 1)  # skip the left subtree and the root
