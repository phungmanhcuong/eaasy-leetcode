class Solution:
    def allPossibleFBT(self, n: int) -> List[Optional[TreeNode]]:
        if n % 2 == 0:
            return []
        trees = {1: [TreeNode(0)]}  # trees[s]: all full binary trees with s nodes
        for size in range(3, n + 1, 2):
            trees[size] = [TreeNode(0, l, r)
                           for left in range(1, size, 2)
                           for l in trees[left]
                           for r in trees[size - 1 - left]]
        return trees[n]
