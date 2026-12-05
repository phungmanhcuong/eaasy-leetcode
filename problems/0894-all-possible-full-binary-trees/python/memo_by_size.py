class Solution:
    def allPossibleFBT(self, n: int) -> List[Optional[TreeNode]]:
        @cache
        def build(size: int) -> List[TreeNode]:
            if size == 1:
                return [TreeNode(0)]
            if size % 2 == 0:
                return []  # a full binary tree has an odd number of nodes
            res = []
            for left in range(1, size, 2):  # nodes in the left subtree
                for l in build(left):
                    for r in build(size - 1 - left):
                        res.append(TreeNode(0, l, r))  # subtrees are shared between results, never modified
            return res

        return build(n)
