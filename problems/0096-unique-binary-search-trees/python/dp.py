class Solution:
    def numTrees(self, n: int) -> int:
        count = [0] * (n + 1)  # count[k]: search trees with k keys
        count[0] = 1  # the empty tree
        for k in range(1, n + 1):
            for left in range(k):
                # the root is the (left + 1)-th smallest key: `left` keys go left, k - 1 - left go right
                count[k] += count[left] * count[k - 1 - left]
        return count[n]
