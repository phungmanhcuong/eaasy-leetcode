class Solution:
    def generateTrees(self, n: int) -> List[Optional[TreeNode]]:
        def build(lo: int, hi: int) -> List[Optional[TreeNode]]:
            """Every search tree that holds exactly the keys lo..hi."""
            if lo > hi:
                return [None]  # one tree with no keys: the empty tree
            res = []
            for root in range(lo, hi + 1):
                lefts = build(lo, root - 1)  # smaller keys go left
                rights = build(root + 1, hi)  # larger keys go right
                for left in lefts:
                    for right in rights:
                        res.append(TreeNode(root, left, right))
            return res

        return build(1, n)
