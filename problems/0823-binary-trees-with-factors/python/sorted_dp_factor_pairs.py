class Solution:
    def numFactoredBinaryTrees(self, arr: List[int]) -> int:
        mod = 1_000_000_007
        trees = {}  # value -> number of trees with that root
        for x in sorted(arr):  # children are smaller than their parent: process in increasing order
            count = 1  # the single node
            for left, left_count in trees.items():
                if x % left == 0:
                    right_count = trees.get(x // left)
                    if right_count:
                        count += left_count * right_count  # left child `left`, right child the cofactor
            trees[x] = count % mod
        return sum(trees.values()) % mod
