class Solution:
    def kthLargestPerfectSubtree(self, root: Optional[TreeNode], k: int) -> int:
        sizes = []

        def height(node) -> int:
            """Height of the subtree if it is perfect, otherwise -1 (an empty tree has height 0)."""
            if not node:
                return 0
            l, r = height(node.left), height(node.right)
            if l < 0 or r < 0 or l != r:
                return -1  # not perfect
            sizes.append((1 << (l + 1)) - 1)  # a perfect subtree of height l + 1
            return l + 1

        height(root)
        sizes.sort(reverse=True)
        return sizes[k - 1] if k <= len(sizes) else -1
