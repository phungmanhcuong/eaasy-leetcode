class Solution:
    def findTarget(self, root: Optional[TreeNode], k: int) -> bool:
        values = []

        def inorder(node: Optional[TreeNode]) -> None:
            if node:
                inorder(node.left)
                values.append(node.val)
                inorder(node.right)

        inorder(root)  # a BST read in order is sorted
        lo, hi = 0, len(values) - 1
        while lo < hi:
            total = values[lo] + values[hi]
            if total == k:
                return True
            if total < k:
                lo += 1
            else:
                hi -= 1
        return False
