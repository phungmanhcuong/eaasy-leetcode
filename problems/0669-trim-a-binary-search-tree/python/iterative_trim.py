class Solution:
    def trimBST(self, root: Optional[TreeNode], low: int, high: int) -> Optional[TreeNode]:
        # 1. find a root that lies inside the range
        while root and not low <= root.val <= high:
            root = root.right if root.val < low else root.left
        # 2. left border: every node on it is >= low, so only left children can be too small
        node = root
        while node:
            while node.left and node.left.val < low:
                node.left = node.left.right  # drop the small child and its left subtree
            node = node.left
        # 3. right border, mirrored
        node = root
        while node:
            while node.right and node.right.val > high:
                node.right = node.right.left
            node = node.right
        return root
